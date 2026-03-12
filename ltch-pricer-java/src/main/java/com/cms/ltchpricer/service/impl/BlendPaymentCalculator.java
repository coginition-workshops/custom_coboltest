package com.cms.ltchpricer.service.impl;

import com.cms.ltchpricer.dto.PricingResponse;
import com.cms.ltchpricer.model.BillRecord;
import com.cms.ltchpricer.model.ProviderRecord;
import com.cms.ltchpricer.model.ReturnCode;
import com.cms.ltchpricer.service.PaymentCalculator;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Blend year payment calculator.
 * During the LTCH PPS transition period, payments are blended between
 * the facility-specific rate and the federal DRG-based rate.
 * Mirrors LTCAL141 section 8000-BLEND.
 *
 * Blend percentages by year:
 *   Year 1: 80% facility + 20% federal
 *   Year 2: 60% facility + 40% federal
 *   Year 3: 40% facility + 60% federal
 *   Year 4: 20% facility + 80% federal
 *   Year 5+: 100% federal (no blend)
 */
public class BlendPaymentCalculator implements PaymentCalculator {

    private final int blendYear;
    private final PaymentCalculator federalCalculator;

    public BlendPaymentCalculator(int blendYear, PaymentCalculator federalCalculator) {
        this.blendYear = blendYear;
        this.federalCalculator = federalCalculator;
    }

    @Override
    public PricingResponse calculate(BillRecord bill, ProviderRecord provider) {
        // First calculate the federal payment
        PricingResponse federalResponse = federalCalculator.calculate(bill, provider);

        // If blend year is 5 or higher, use 100% federal
        if (blendYear >= 5) {
            return federalResponse;
        }

        // Determine blend percentages
        BigDecimal facilityPct;
        BigDecimal federalPct;
        switch (blendYear) {
            case 1:
                facilityPct = new BigDecimal("0.80");
                federalPct = new BigDecimal("0.20");
                break;
            case 2:
                facilityPct = new BigDecimal("0.60");
                federalPct = new BigDecimal("0.40");
                break;
            case 3:
                facilityPct = new BigDecimal("0.40");
                federalPct = new BigDecimal("0.60");
                break;
            case 4:
                facilityPct = new BigDecimal("0.20");
                federalPct = new BigDecimal("0.80");
                break;
            default:
                // Should not reach here, but treat as 100% federal
                return federalResponse;
        }

        // Calculate facility-specific payment
        BigDecimal facSpecRate = provider.getFacSpecRate();
        if (facSpecRate == null || facSpecRate.compareTo(BigDecimal.ZERO) == 0) {
            // No facility-specific rate available, use 100% federal
            return federalResponse;
        }

        // Facility payment = facility-specific rate * covered days * COLA
        BigDecimal cola = provider.getCola() != null ? provider.getCola() : BigDecimal.ONE;
        int covDays = bill.getCovDays() != null ? bill.getCovDays() : bill.getLos();
        BigDecimal facilityPayment = facSpecRate.multiply(cola).setScale(2, RoundingMode.HALF_UP);

        // Federal payment from the normal/short-stay calculator
        BigDecimal federalPayment = federalResponse.getFedPayAmt();
        if (federalPayment == null) {
            federalPayment = BigDecimal.ZERO;
        }

        // Blended payment
        BigDecimal blendedPayment = facilityPayment.multiply(facilityPct)
                .add(federalPayment.multiply(federalPct))
                .setScale(2, RoundingMode.HALF_UP);

        // Add outlier from federal calculation
        BigDecimal outlierPayAmt = federalResponse.getOutlierPayAmt();
        if (outlierPayAmt == null) {
            outlierPayAmt = BigDecimal.ZERO;
        }
        BigDecimal finalPayAmt = blendedPayment.add(outlierPayAmt).setScale(2, RoundingMode.HALF_UP);

        // Determine return code based on blend year and whether there's an outlier/short-stay
        ReturnCode rtc = determineBlendReturnCode(federalResponse, outlierPayAmt);

        // Update the response with blend-specific data
        federalResponse.setReturnCode(rtc.getCode());
        federalResponse.setReturnCodeMessage(rtc.getDescription());
        federalResponse.setPaid(rtc.isPaid());
        federalResponse.setFedPayAmt(blendedPayment);
        federalResponse.setFinalPayAmt(finalPayAmt);
        federalResponse.setBlendYear(blendYear);
        federalResponse.setNewFacSpecRate(facSpecRate);
        federalResponse.setCola(cola);

        return federalResponse;
    }

    private ReturnCode determineBlendReturnCode(PricingResponse federalResponse, BigDecimal outlierPayAmt) {
        boolean hasOutlier = outlierPayAmt.compareTo(BigDecimal.ZERO) > 0;
        boolean isShortStay = isShortStayResponse(federalResponse);

        // Return codes 04-19 cover blend years 1-4 with normal/short-stay and outlier/no-outlier
        int baseCode;
        switch (blendYear) {
            case 1: baseCode = 4; break;
            case 2: baseCode = 8; break;
            case 3: baseCode = 12; break;
            case 4: baseCode = 16; break;
            default: return ReturnCode.RTC_00;
        }

        // Offset: +0 = normal no outlier, +1 = normal with outlier,
        //         +2 = short-stay no outlier, +3 = short-stay with outlier
        int offset = 0;
        if (isShortStay) {
            offset += 2;
        }
        if (hasOutlier) {
            offset += 1;
        }

        String code = String.format("%02d", baseCode + offset);
        ReturnCode rtc = ReturnCode.fromCode(code);
        return rtc != null ? rtc : ReturnCode.RTC_00;
    }

    private boolean isShortStayResponse(PricingResponse response) {
        if (response.getReturnCode() == null) {
            return false;
        }
        int code = Integer.parseInt(response.getReturnCode());
        return code >= 20 && code <= 27;
    }
}
