package com.cms.ltchpricer.service.impl;

import com.cms.ltchpricer.dto.PricingResponse;
import com.cms.ltchpricer.model.BillRecord;
import com.cms.ltchpricer.model.LtchDrg;
import com.cms.ltchpricer.model.ProviderRecord;
import com.cms.ltchpricer.model.ReturnCode;
import com.cms.ltchpricer.service.PaymentCalculator;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Normal DRG payment calculator.
 * Implements the standard LTCH PPS payment calculation for stays
 * that meet or exceed the LTCH DRG average LOS.
 * Mirrors LTCAL141 section 3000-CALC-PAYMENT.
 *
 * Formula:
 *   drgAdjPayAmt = stdFedRate * relativeWeight * bdgtNeutRate
 *   laborPortion = drgAdjPayAmt * natLaborPct
 *   nonLaborPortion = drgAdjPayAmt * natNonlaborPct
 *   wageAdjustedPayment = (laborPortion * wageIndex) + (nonLaborPortion * cola)
 *   fedPayAmt = wageAdjustedPayment
 *   finalPayAmt = fedPayAmt + outlierPayAmt
 */
public class NormalPaymentCalculator implements PaymentCalculator {

    private final BigDecimal stdFedRate;
    private final BigDecimal bdgtNeutRate;
    private final BigDecimal natLaborPct;
    private final BigDecimal natNonlaborPct;
    private final BigDecimal wageIndex;
    private final BigDecimal cola;
    private final LtchDrg ltchDrg;

    public NormalPaymentCalculator(BigDecimal stdFedRate, BigDecimal bdgtNeutRate,
                                    BigDecimal natLaborPct, BigDecimal natNonlaborPct,
                                    BigDecimal wageIndex, BigDecimal cola,
                                    LtchDrg ltchDrg) {
        this.stdFedRate = stdFedRate;
        this.bdgtNeutRate = bdgtNeutRate;
        this.natLaborPct = natLaborPct;
        this.natNonlaborPct = natNonlaborPct;
        this.wageIndex = wageIndex;
        this.cola = cola;
        this.ltchDrg = ltchDrg;
    }

    @Override
    public PricingResponse calculate(BillRecord bill, ProviderRecord provider) {
        PricingResponse response = new PricingResponse();

        BigDecimal relativeWeight = ltchDrg.getRelativeWeight();

        // DRG-adjusted payment = stdFedRate * relativeWeight * bdgtNeutRate
        BigDecimal drgAdjPayAmt = stdFedRate
                .multiply(relativeWeight)
                .multiply(bdgtNeutRate)
                .setScale(2, RoundingMode.HALF_UP);

        // Labor and non-labor portions
        BigDecimal laborPortion = drgAdjPayAmt.multiply(natLaborPct);
        BigDecimal nonLaborPortion = drgAdjPayAmt.multiply(natNonlaborPct);

        // Wage-adjusted payment
        BigDecimal wageAdjusted = laborPortion.multiply(wageIndex)
                .add(nonLaborPortion.multiply(cola))
                .setScale(2, RoundingMode.HALF_UP);

        // Calculate outlier
        BigDecimal outlierPayAmt = calculateOutlier(bill, provider, wageAdjusted);
        boolean hasOutlier = outlierPayAmt.compareTo(BigDecimal.ZERO) > 0;

        // Final payment
        BigDecimal finalPayAmt = wageAdjusted.add(outlierPayAmt).setScale(2, RoundingMode.HALF_UP);

        // Determine return code
        ReturnCode rtc = hasOutlier ? ReturnCode.RTC_01 : ReturnCode.RTC_00;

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
        response.setAvgLos(ltchDrg.getAverageLos());
        response.setIppsThreshold(ltchDrg.getIppsThreshold());
        response.setDrgAdjPayAmt(drgAdjPayAmt);
        response.setFedPayAmt(wageAdjusted);
        response.setOutlierPayAmt(outlierPayAmt);
        response.setFinalPayAmt(finalPayAmt);
        response.setLos(bill.getLos());
        response.setSubmDrgCode(String.format("%03d", bill.getDrgCode()));
        response.setNewFacSpecRate(provider.getFacSpecRate());

        return response;
    }

    /**
     * Calculate cost outlier payment.
     * Mirrors LTCAL141 section 7000-CALC-OUTLIER.
     *
     * outlierThreshold = drgAdjPayAmt + fixedLossAmount (currently using charge threshold approach)
     * facCosts = coveredCharges * operCstchgRatio
     * If facCosts > outlierThreshold, outlierPayAmt = 0.80 * (facCosts - outlierThreshold)
     */
    private BigDecimal calculateOutlier(BillRecord bill, ProviderRecord provider,
                                         BigDecimal wageAdjustedPayment) {
        if (bill.getCovCharges() == null || provider.getOperCstchgRatio() == null) {
            return BigDecimal.ZERO;
        }

        // Calculate facility costs = covered charges * operating cost-to-charge ratio
        BigDecimal facCosts = bill.getCovCharges()
                .multiply(provider.getOperCstchgRatio())
                .setScale(2, RoundingMode.HALF_UP);

        // Outlier threshold = wage-adjusted payment + fixed loss amount
        // The fixed loss amount is a CMS-published constant; using a representative value
        BigDecimal fixedLossAmount = new BigDecimal("14972.91");
        BigDecimal outlierThreshold = wageAdjustedPayment.add(fixedLossAmount)
                .setScale(2, RoundingMode.HALF_UP);

        // If facility costs exceed the threshold, pay 80% of the excess
        if (facCosts.compareTo(outlierThreshold) > 0) {
            BigDecimal excess = facCosts.subtract(outlierThreshold);
            return excess.multiply(new BigDecimal("0.80")).setScale(2, RoundingMode.HALF_UP);
        }

        return BigDecimal.ZERO;
    }
}
