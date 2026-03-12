package com.cms.ltchpricer.service.impl;

import com.cms.ltchpricer.model.BillRecord;
import com.cms.ltchpricer.model.IppsDrg;
import com.cms.ltchpricer.model.LtchDrg;
import com.cms.ltchpricer.model.ProviderRecord;
import com.cms.ltchpricer.repository.IppsDrgRepository;
import com.cms.ltchpricer.repository.LtchDrgRepository;
import com.cms.ltchpricer.service.PaymentCalculator;
import com.cms.ltchpricer.service.PaymentCalculatorFactory;
import com.cms.ltchpricer.service.WageIndexService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/**
 * Factory that selects the appropriate PaymentCalculator implementation
 * based on bill and provider characteristics.
 * Mirrors LTCAL141 section 3000-CALC-PAYMENT decision tree.
 */
@Service
public class PaymentCalculatorFactoryImpl implements PaymentCalculatorFactory {

    private final LtchDrgRepository ltchDrgRepo;
    private final IppsDrgRepository ippsDrgRepo;
    private final WageIndexService wageIndexService;

    public PaymentCalculatorFactoryImpl(LtchDrgRepository ltchDrgRepo,
                                         IppsDrgRepository ippsDrgRepo,
                                         WageIndexService wageIndexService) {
        this.ltchDrgRepo = ltchDrgRepo;
        this.ippsDrgRepo = ippsDrgRepo;
        this.wageIndexService = wageIndexService;
    }

    @Override
    public PaymentCalculator getCalculator(BillRecord bill, ProviderRecord provider) {
        // Determine fiscal year from discharge date
        int fiscalYear = determineFiscalYear(bill);

        // Look up LTCH DRG
        String drgCodeStr = String.format("%03d", bill.getDrgCode());
        LtchDrg ltchDrg = ltchDrgRepo.findByFiscalYearAndDrgCode(fiscalYear, drgCodeStr)
                .orElse(null);

        if (ltchDrg == null) {
            throw new IllegalArgumentException("LTCH DRG not found for fiscal year " + fiscalYear
                    + " and DRG code " + drgCodeStr);
        }

        // Look up IPPS DRG (needed for short-stay calculations)
        IppsDrg ippsDrg = ippsDrgRepo.findByFiscalYearAndDrgCode(fiscalYear, drgCodeStr)
                .orElse(null);

        // Assemble PPS variables from provider record
        BigDecimal stdFedRate = provider.getFacSpecRate() != null ? provider.getFacSpecRate() : new BigDecimal("40607.31");
        BigDecimal bdgtNeutRate = provider.getPrufUpdteFactor() != null ? provider.getPrufUpdteFactor() : BigDecimal.ONE;
        BigDecimal natLaborPct = new BigDecimal("0.62537");
        BigDecimal natNonlaborPct = new BigDecimal("0.37463");
        BigDecimal cola = provider.getCola() != null ? provider.getCola() : BigDecimal.ONE;

        // Get LTCH wage index for the provider's CBSA
        String cbsa = provider.getGeoLocCbsa();
        BigDecimal wageIndex = BigDecimal.ONE;
        BigDecimal ippsWageIndex = BigDecimal.ONE;

        if (cbsa != null) {
            var ltchWi = wageIndexService.findLtchWageIndex(cbsa, bill.getDischargeDate());
            if (ltchWi != null) {
                wageIndex = ltchWi.getWageIndex1();
            }
            var ippsWi = wageIndexService.findIppsWageIndex(cbsa, bill.getDischargeDate());
            if (ippsWi != null) {
                ippsWageIndex = ippsWi.getWageIndex();
            }
        }

        // Check for special wage index on provider
        if (provider.getSpecialWageIndex() != null
                && provider.getSpecialWageIndex().compareTo(BigDecimal.ZERO) > 0) {
            wageIndex = provider.getSpecialWageIndex();
        }

        // Determine if short-stay outlier: actual LOS < LTCH DRG average LOS
        boolean isShortStay = bill.getLos() < ltchDrg.getAverageLos().intValue();

        // Determine blend year from provider
        int blendYear = provider.getPpsBlendYrInd() != null ? provider.getPpsBlendYrInd() : 5;

        // Select calculator
        PaymentCalculator baseCalculator;
        if (isShortStay) {
            baseCalculator = new ShortStayPaymentCalculator(
                    stdFedRate, bdgtNeutRate, natLaborPct, natNonlaborPct,
                    wageIndex, cola, ltchDrg, ippsDrg, ippsWageIndex);
        } else {
            baseCalculator = new NormalPaymentCalculator(
                    stdFedRate, bdgtNeutRate, natLaborPct, natNonlaborPct,
                    wageIndex, cola, ltchDrg);
        }

        // If blend year 1-4, wrap in BlendPaymentCalculator
        if (blendYear >= 1 && blendYear <= 4) {
            return new BlendPaymentCalculator(blendYear, baseCalculator);
        }

        return baseCalculator;
    }

    /**
     * Determine the CMS fiscal year from the bill's discharge date.
     * CMS fiscal year runs October 1 through September 30.
     * e.g., a discharge on March 15, 2014 is in FY 2014 (Oct 2013 - Sep 2014).
     */
    private int determineFiscalYear(BillRecord bill) {
        if (bill.getDischargeDate() == null) {
            return 2014; // default
        }
        int year = bill.getDischargeDate().getYear();
        int month = bill.getDischargeDate().getMonthValue();
        // If October or later, it's the next fiscal year
        return month >= 10 ? year + 1 : year;
    }
}
