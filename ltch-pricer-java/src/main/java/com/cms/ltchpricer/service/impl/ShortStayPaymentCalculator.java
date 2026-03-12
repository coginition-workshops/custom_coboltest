package com.cms.ltchpricer.service.impl;

import com.cms.ltchpricer.dto.PricingResponse;
import com.cms.ltchpricer.model.BillRecord;
import com.cms.ltchpricer.model.IppsDrg;
import com.cms.ltchpricer.model.LtchDrg;
import com.cms.ltchpricer.model.ProviderRecord;
import com.cms.ltchpricer.model.ReturnCode;
import com.cms.ltchpricer.service.PaymentCalculator;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Short-stay outlier payment calculator.
 * For stays shorter than the LTCH DRG average LOS, the payment is the
 * LOWEST of three options:
 *   Option A: Estimated cost (covered charges * cost-to-charge ratio)
 *   Option B: LTC-DRG per diem (full DRG payment / avg LOS * actual LOS)
 *   Option C: IPPS comparable amount (using IPPS DRG weight)
 *
 * Additionally, a blend of per diem and IPPS comparable may apply.
 * Mirrors LTCAL141 section 5000-CALC-SSO-PAYMENT.
 */
public class ShortStayPaymentCalculator implements PaymentCalculator {

    private final BigDecimal stdFedRate;
    private final BigDecimal bdgtNeutRate;
    private final BigDecimal natLaborPct;
    private final BigDecimal natNonlaborPct;
    private final BigDecimal wageIndex;
    private final BigDecimal cola;
    private final LtchDrg ltchDrg;
    private final IppsDrg ippsDrg;
    private final BigDecimal ippsWageIndex;

    public ShortStayPaymentCalculator(BigDecimal stdFedRate, BigDecimal bdgtNeutRate,
                                       BigDecimal natLaborPct, BigDecimal natNonlaborPct,
                                       BigDecimal wageIndex, BigDecimal cola,
                                       LtchDrg ltchDrg, IppsDrg ippsDrg,
                                       BigDecimal ippsWageIndex) {
        this.stdFedRate = stdFedRate;
        this.bdgtNeutRate = bdgtNeutRate;
        this.natLaborPct = natLaborPct;
        this.natNonlaborPct = natNonlaborPct;
        this.wageIndex = wageIndex;
        this.cola = cola;
        this.ltchDrg = ltchDrg;
        this.ippsDrg = ippsDrg;
        this.ippsWageIndex = ippsWageIndex != null ? ippsWageIndex : wageIndex;
    }

    @Override
    public PricingResponse calculate(BillRecord bill, ProviderRecord provider) {
        PricingResponse response = new PricingResponse();

        BigDecimal relativeWeight = ltchDrg.getRelativeWeight();
        int actualLos = bill.getLos();
        BigDecimal avgLos = ltchDrg.getAverageLos();

        // Calculate full normal DRG payment (wage-adjusted)
        BigDecimal fullDrgPayment = calculateWageAdjustedPayment(stdFedRate, relativeWeight, bdgtNeutRate);

        // Option A: Estimated cost = covered charges * cost-to-charge ratio
        BigDecimal optionA = BigDecimal.ZERO;
        if (bill.getCovCharges() != null && provider.getOperCstchgRatio() != null) {
            optionA = bill.getCovCharges()
                    .multiply(provider.getOperCstchgRatio())
                    .setScale(2, RoundingMode.HALF_UP);
        }

        // Option B: LTC-DRG per diem = (full DRG payment / avg LOS) * actual LOS
        BigDecimal optionB = BigDecimal.ZERO;
        if (avgLos.compareTo(BigDecimal.ZERO) > 0) {
            BigDecimal perDiem = fullDrgPayment.divide(avgLos, 6, RoundingMode.HALF_UP);
            optionB = perDiem.multiply(BigDecimal.valueOf(actualLos))
                    .setScale(2, RoundingMode.HALF_UP);
        }

        // Option C: IPPS comparable amount
        BigDecimal optionC = calculateIppsComparableAmount(bill, provider);

        // Option D: Blend of per diem (50%) and IPPS comparable (50%)
        BigDecimal optionD = BigDecimal.ZERO;
        if (optionB.compareTo(BigDecimal.ZERO) > 0 && optionC.compareTo(BigDecimal.ZERO) > 0) {
            optionD = optionB.multiply(new BigDecimal("0.50"))
                    .add(optionC.multiply(new BigDecimal("0.50")))
                    .setScale(2, RoundingMode.HALF_UP);
        }

        // Select the lowest payment option
        BigDecimal selectedPayment;
        ReturnCode rtc;

        // Determine which option is lowest (skip zero options)
        selectedPayment = fullDrgPayment; // fallback
        rtc = ReturnCode.RTC_20; // default: estimated cost

        if (optionA.compareTo(BigDecimal.ZERO) > 0) {
            selectedPayment = optionA;
            rtc = ReturnCode.RTC_20;
        }

        if (optionB.compareTo(BigDecimal.ZERO) > 0 &&
                (selectedPayment.compareTo(BigDecimal.ZERO) == 0 || optionB.compareTo(selectedPayment) < 0)) {
            selectedPayment = optionB;
            rtc = ReturnCode.RTC_21;
        }

        if (optionC.compareTo(BigDecimal.ZERO) > 0 &&
                (selectedPayment.compareTo(BigDecimal.ZERO) == 0 || optionC.compareTo(selectedPayment) < 0)) {
            selectedPayment = optionC;
            rtc = ReturnCode.RTC_26;
        }

        if (optionD.compareTo(BigDecimal.ZERO) > 0 &&
                (selectedPayment.compareTo(BigDecimal.ZERO) == 0 || optionD.compareTo(selectedPayment) < 0)) {
            selectedPayment = optionD;
            rtc = ReturnCode.RTC_22;
        }

        // Calculate outlier on the selected short-stay payment
        BigDecimal outlierPayAmt = calculateShortStayOutlier(bill, provider, selectedPayment);
        boolean hasOutlier = outlierPayAmt.compareTo(BigDecimal.ZERO) > 0;

        // Adjust return code for outlier variants
        if (hasOutlier) {
            if (rtc == ReturnCode.RTC_21) {
                rtc = ReturnCode.RTC_24;
            } else if (rtc == ReturnCode.RTC_22) {
                rtc = ReturnCode.RTC_25;
            } else if (rtc == ReturnCode.RTC_26) {
                rtc = ReturnCode.RTC_27;
            }
        }

        BigDecimal finalPayAmt = selectedPayment.add(outlierPayAmt).setScale(2, RoundingMode.HALF_UP);

        // Populate response
        response.setReturnCode(rtc.getCode());
        response.setReturnCodeMessage(rtc.getDescription());
        response.setPaid(rtc.isPaid());
        response.setStdFedRate(stdFedRate);
        response.setBdgtNeutRate(bdgtNeutRate);
        response.setNatLaborPct(natLaborPct);
        response.setNatNonlaborPct(natNonlaborPct);
        response.setWageIndex(wageIndex);
        response.setCola(cola);
        response.setRelativeWeight(relativeWeight);
        response.setAvgLos(avgLos);
        response.setIppsThreshold(ltchDrg.getIppsThreshold());
        response.setDrgAdjPayAmt(fullDrgPayment);
        response.setFedPayAmt(selectedPayment);
        response.setOutlierPayAmt(outlierPayAmt);
        response.setFinalPayAmt(finalPayAmt);
        response.setLos(actualLos);
        response.setSubmDrgCode(String.format("%03d", bill.getDrgCode()));
        response.setNewFacSpecRate(provider.getFacSpecRate());

        if (bill.getCovCharges() != null && provider.getOperCstchgRatio() != null) {
            response.setFacCosts(optionA);
        }

        return response;
    }

    private BigDecimal calculateWageAdjustedPayment(BigDecimal fedRate, BigDecimal weight,
                                                      BigDecimal budgetNeutRate) {
        BigDecimal drgAdjPay = fedRate.multiply(weight).multiply(budgetNeutRate)
                .setScale(2, RoundingMode.HALF_UP);
        BigDecimal laborPortion = drgAdjPay.multiply(natLaborPct);
        BigDecimal nonLaborPortion = drgAdjPay.multiply(natNonlaborPct);
        return laborPortion.multiply(wageIndex)
                .add(nonLaborPortion.multiply(cola))
                .setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Calculate IPPS comparable amount using IPPS DRG weight and wage index.
     * This simulates what a regular acute care hospital would be paid for the same DRG.
     */
    private BigDecimal calculateIppsComparableAmount(BillRecord bill, ProviderRecord provider) {
        if (ippsDrg == null) {
            return BigDecimal.ZERO;
        }

        // IPPS base rate (national standardized amount) - representative FY2014 value
        BigDecimal ippsBaseRate = new BigDecimal("5287.52");

        BigDecimal ippsWeight = ippsDrg.getWeight();
        BigDecimal ippsPayment = ippsBaseRate.multiply(ippsWeight);

        // Wage adjust using IPPS wage index
        BigDecimal laborShare = new BigDecimal("0.6860");
        BigDecimal nonLaborShare = new BigDecimal("0.3140");
        BigDecimal ippsLabor = ippsPayment.multiply(laborShare).multiply(ippsWageIndex);
        BigDecimal ippsNonLabor = ippsPayment.multiply(nonLaborShare);

        return ippsLabor.add(ippsNonLabor).setScale(2, RoundingMode.HALF_UP);
    }

    private BigDecimal calculateShortStayOutlier(BillRecord bill, ProviderRecord provider,
                                                   BigDecimal basePayment) {
        if (bill.getCovCharges() == null || provider.getOperCstchgRatio() == null) {
            return BigDecimal.ZERO;
        }

        BigDecimal facCosts = bill.getCovCharges()
                .multiply(provider.getOperCstchgRatio())
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal fixedLossAmount = new BigDecimal("14972.91");
        BigDecimal outlierThreshold = basePayment.add(fixedLossAmount)
                .setScale(2, RoundingMode.HALF_UP);

        if (facCosts.compareTo(outlierThreshold) > 0) {
            BigDecimal excess = facCosts.subtract(outlierThreshold);
            return excess.multiply(new BigDecimal("0.80")).setScale(2, RoundingMode.HALF_UP);
        }

        return BigDecimal.ZERO;
    }
}
