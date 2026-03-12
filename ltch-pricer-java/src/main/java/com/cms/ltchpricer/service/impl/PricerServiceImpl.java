package com.cms.ltchpricer.service.impl;

import com.cms.ltchpricer.dto.PricingRequest;
import com.cms.ltchpricer.dto.PricingResponse;
import com.cms.ltchpricer.model.BillRecord;
import com.cms.ltchpricer.model.PpsResult;
import com.cms.ltchpricer.model.ProviderRecord;
import com.cms.ltchpricer.model.ReturnCode;
import com.cms.ltchpricer.repository.PpsResultRepository;
import com.cms.ltchpricer.repository.ProviderRecordRepository;
import com.cms.ltchpricer.service.PaymentCalculator;
import com.cms.ltchpricer.service.PaymentCalculatorFactory;
import com.cms.ltchpricer.service.PricerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;

/**
 * Main LTCH PPS pricing service implementation.
 * Orchestrates the full pricing workflow mirroring LTCAL141 PROCEDURE DIVISION:
 *   1. Validate bill input (1000-EDIT-THE-BILL-INFO)
 *   2. Look up provider record (1500-LOOKUP-PROVIDER)
 *   3. Validate provider (1600-EDIT-PROVIDER)
 *   4. Validate DRG code (1700-EDIT-DRG-CODE)
 *   5. Calculate payment via factory/strategy (3000-CALC-PAYMENT through 8000-BLEND)
 *   6. Persist result (9000-MOVE-RESULTS)
 */
@Service
public class PricerServiceImpl implements PricerService {

    private static final Logger log = LoggerFactory.getLogger(PricerServiceImpl.class);

    private static final String CALC_VERSION = "V14.1";
    private static final LocalDate EARLIEST_ALLOWED_DATE = LocalDate.of(2002, 10, 1);

    private final ProviderRecordRepository providerRepo;
    private final PpsResultRepository ppsResultRepo;
    private final PaymentCalculatorFactory calculatorFactory;

    public PricerServiceImpl(ProviderRecordRepository providerRepo,
                              PpsResultRepository ppsResultRepo,
                              PaymentCalculatorFactory calculatorFactory) {
        this.providerRepo = providerRepo;
        this.ppsResultRepo = ppsResultRepo;
        this.calculatorFactory = calculatorFactory;
    }

    @Override
    public PricingResponse calculatePrice(PricingRequest request) {
        // 1. Map request to BillRecord
        BillRecord bill = mapToBillRecord(request);

        // 2. Validate bill input (1000-EDIT-THE-BILL-INFO)
        PricingResponse errorResponse = validateBillInput(bill);
        if (errorResponse != null) {
            persistResult(errorResponse, bill);
            return errorResponse;
        }

        // 3. Look up provider record
        ProviderRecord provider = providerRepo.findByProviderNo(bill.getProviderNo())
                .orElse(null);
        if (provider == null) {
            return buildErrorResponse(ReturnCode.RTC_59, bill);
        }

        // 4. Validate provider (1600-EDIT-PROVIDER)
        errorResponse = validateProvider(provider, bill);
        if (errorResponse != null) {
            persistResult(errorResponse, bill);
            return errorResponse;
        }

        // 5. Calculate payment via factory (selects normal DRG, short-stay, or blend)
        PricingResponse response;
        try {
            PaymentCalculator calculator = calculatorFactory.getCalculator(bill, provider);
            response = calculator.calculate(bill, provider);
        } catch (IllegalArgumentException e) {
            // DRG not found in table
            log.warn("DRG lookup failed: {}", e.getMessage());
            return buildErrorResponse(ReturnCode.RTC_54, bill);
        }

        // 6. Populate common output fields
        response.setCalcVersCd(CALC_VERSION);
        response.setCbsa(provider.getGeoLocCbsa());
        response.setMsa(provider.getGeoLocMsa());
        response.setRegDaysUsed(bill.getCovDays());
        response.setLtrDaysUsed(bill.getLtrDays());

        // 7. Persist and return
        persistResult(response, bill);
        return response;
    }

    /**
     * Map PricingRequest DTO to BillRecord value object.
     */
    private BillRecord mapToBillRecord(PricingRequest request) {
        BillRecord bill = new BillRecord();
        bill.setNpi(request.getNpi());
        bill.setProviderNo(request.getProviderNo());
        bill.setPatientStatus(request.getPatientStatus());
        bill.setDrgCode(request.getDrgCode());
        bill.setLos(request.getLos());
        bill.setCovDays(request.getCoveredDays());
        bill.setLtrDays(request.getLifetimeReserveDays());
        bill.setDischargeDate(request.getDischargeDate());
        bill.setCovCharges(request.getCoveredCharges());
        bill.setSpecPayInd(request.getSpecialPayIndicator());
        return bill;
    }

    /**
     * Validate bill input fields.
     * Mirrors LTCAL141 section 1000-EDIT-THE-BILL-INFO.
     * Returns an error PricingResponse if validation fails, null if OK.
     */
    private PricingResponse validateBillInput(BillRecord bill) {
        // Provider number is required
        if (bill.getProviderNo() == null || bill.getProviderNo().isBlank()) {
            return buildErrorResponse(ReturnCode.RTC_59, bill);
        }

        // DRG code is required
        if (bill.getDrgCode() == null || bill.getDrgCode() < 1 || bill.getDrgCode() > 999) {
            return buildErrorResponse(ReturnCode.RTC_54, bill);
        }

        // LOS validation
        if (bill.getLos() == null || bill.getLos() < 1 || bill.getLos() > 999) {
            return buildErrorResponse(ReturnCode.RTC_56, bill);
        }

        // Covered days validation
        if (bill.getCovDays() == null || bill.getCovDays() < 1) {
            return buildErrorResponse(ReturnCode.RTC_62, bill);
        }

        // Lifetime reserve days validation
        if (bill.getLtrDays() != null) {
            if (bill.getLtrDays() > 60) {
                return buildErrorResponse(ReturnCode.RTC_61, bill);
            }
            if (bill.getLtrDays() > bill.getCovDays()) {
                return buildErrorResponse(ReturnCode.RTC_62, bill);
            }
        }

        // Discharge date validation
        if (bill.getDischargeDate() == null) {
            return buildErrorResponse(ReturnCode.RTC_55, bill);
        }

        // Cannot process bills older than 5 years before the PPS start
        if (bill.getDischargeDate().isBefore(EARLIEST_ALLOWED_DATE)) {
            return buildErrorResponse(ReturnCode.RTC_98, bill);
        }

        // Covered charges validation
        if (bill.getCovCharges() == null || bill.getCovCharges().compareTo(BigDecimal.ZERO) < 0) {
            return buildErrorResponse(ReturnCode.RTC_58, bill);
        }

        return null; // all validations passed
    }

    /**
     * Validate provider record.
     * Mirrors LTCAL141 section 1600-EDIT-PROVIDER.
     */
    private PricingResponse validateProvider(ProviderRecord provider, BillRecord bill) {
        // Check provider termination
        if (provider.getTerminationDate() != null
                && bill.getDischargeDate() != null
                && bill.getDischargeDate().isAfter(provider.getTerminationDate())) {
            return buildErrorResponse(ReturnCode.RTC_51, bill);
        }

        // Check waiver state
        if ("Y".equalsIgnoreCase(provider.getWaiverCode())) {
            return buildErrorResponse(ReturnCode.RTC_53, bill);
        }

        // Check facility specific rate and COLA are numeric/valid
        if (provider.getFacSpecRate() != null
                && provider.getFacSpecRate().compareTo(BigDecimal.ZERO) < 0) {
            return buildErrorResponse(ReturnCode.RTC_50, bill);
        }

        // Check provider state code
        if (provider.getStateCode() == null || provider.getStateCode().isBlank()) {
            return buildErrorResponse(ReturnCode.RTC_68, bill);
        }

        // Check blend indicator
        Integer blendYr = provider.getPpsBlendYrInd();
        if (blendYr != null && (blendYr < 1 || blendYr > 5)) {
            return buildErrorResponse(ReturnCode.RTC_72, bill);
        }

        // Check discharge date vs provider effective date
        if (provider.getEffDate() != null && bill.getDischargeDate() != null
                && bill.getDischargeDate().isBefore(provider.getEffDate())) {
            return buildErrorResponse(ReturnCode.RTC_55, bill);
        }

        // Check provider FY begin date
        if (provider.getFyBeginDate() != null
                && provider.getFyBeginDate().isBefore(EARLIEST_ALLOWED_DATE)) {
            return buildErrorResponse(ReturnCode.RTC_74, bill);
        }

        // Check discharge before provider fiscal year begin
        if (provider.getFyBeginDate() != null && bill.getDischargeDate() != null
                && bill.getDischargeDate().isBefore(provider.getFyBeginDate())) {
            return buildErrorResponse(ReturnCode.RTC_73, bill);
        }

        // Check operating cost-to-charge ratio
        if (provider.getOperCstchgRatio() != null
                && provider.getOperCstchgRatio().compareTo(BigDecimal.ZERO) < 0) {
            return buildErrorResponse(ReturnCode.RTC_65, bill);
        }

        return null; // all validations passed
    }

    /**
     * Build an error PricingResponse for a given return code.
     */
    private PricingResponse buildErrorResponse(ReturnCode rtc, BillRecord bill) {
        PricingResponse response = new PricingResponse();
        response.setReturnCode(rtc.getCode());
        response.setReturnCodeMessage(rtc.getDescription());
        response.setPaid(rtc.isPaid());
        if (bill.getDrgCode() != null) {
            response.setSubmDrgCode(String.format("%03d", bill.getDrgCode()));
        }
        response.setLos(bill.getLos());
        response.setCalcVersCd(CALC_VERSION);
        return response;
    }

    /**
     * Persist the pricing result to the database for audit.
     */
    private void persistResult(PricingResponse response, BillRecord bill) {
        try {
            PpsResult result = new PpsResult();
            result.setReturnCode(response.getReturnCode());
            result.setChargeThreshold(response.getChargeThreshold());
            result.setMsa(response.getMsa());
            result.setWageIndex(response.getWageIndex());
            result.setAvgLos(response.getAvgLos());
            result.setRelativeWeight(response.getRelativeWeight());
            result.setOutlierPayAmt(response.getOutlierPayAmt());
            result.setLos(response.getLos());
            result.setDrgAdjPayAmt(response.getDrgAdjPayAmt());
            result.setFedPayAmt(response.getFedPayAmt());
            result.setFinalPayAmt(response.getFinalPayAmt());
            result.setFacCosts(response.getFacCosts());
            result.setNewFacSpecRate(response.getNewFacSpecRate());
            result.setOutlierThreshold(response.getOutlierThreshold());
            result.setSubmDrgCode(response.getSubmDrgCode());
            result.setCalcVersCd(response.getCalcVersCd());
            result.setRegDaysUsed(response.getRegDaysUsed());
            result.setLtrDaysUsed(response.getLtrDaysUsed());
            result.setBlendYear(response.getBlendYear());
            result.setColaValue(response.getCola());
            result.setNatLaborPct(response.getNatLaborPct());
            result.setNatNonlaborPct(response.getNatNonlaborPct());
            result.setStdFedRate(response.getStdFedRate());
            result.setBdgtNeutRate(response.getBdgtNeutRate());
            result.setIppsThreshold(response.getIppsThreshold());
            result.setCotInd(response.getCotInd());
            result.setPcInd(response.getPcInd());
            result.setCbsa(response.getCbsa());
            result.setProviderNo(bill.getProviderNo());
            result.setDrgCode(bill.getDrgCode() != null ? String.format("%03d", bill.getDrgCode()) : null);
            result.setDischargeDate(bill.getDischargeDate());
            result.setCreatedAt(OffsetDateTime.now());
            result.setUpdatedAt(OffsetDateTime.now());

            ppsResultRepo.save(result);
        } catch (Exception e) {
            log.warn("Failed to persist pricing result: {}", e.getMessage());
        }
    }
}
