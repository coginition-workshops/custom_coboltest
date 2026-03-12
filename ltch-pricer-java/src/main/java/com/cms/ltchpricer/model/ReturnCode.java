package com.cms.ltchpricer.model;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Return Code enum mapping all COBOL return codes (00-98) to human-readable descriptions.
 * Based on LTCAL141 lines 295-407.
 * Codes 00-49 indicate how the bill was paid.
 * Codes 50-99 indicate why the bill was not paid.
 */
@Schema(description = "LTCH PPS return codes: 00-49 = how the bill was paid, 50-99 = why the bill was not paid")
public enum ReturnCode {

    // --- Codes 00-49: How the bill was paid ---
    RTC_00("00", "Normal DRG payment without outlier"),
    RTC_01("01", "Normal DRG payment with outlier"),
    RTC_04("04", "Blend Year 1 - 80% facility rate plus 20% normal DRG payment without outlier"),
    RTC_05("05", "Blend Year 1 - 80% facility rate plus 20% normal DRG payment with outlier"),
    RTC_06("06", "Blend Year 1 - 80% facility rate plus 20% short stay payment without outlier"),
    RTC_07("07", "Blend Year 1 - 80% facility rate plus 20% short stay payment with outlier"),
    RTC_08("08", "Blend Year 2 - 60% facility rate plus 40% normal DRG payment without outlier"),
    RTC_09("09", "Blend Year 2 - 60% facility rate plus 40% normal DRG payment with outlier"),
    RTC_10("10", "Blend Year 2 - 60% facility rate plus 40% short stay payment without outlier"),
    RTC_11("11", "Blend Year 2 - 60% facility rate plus 40% short stay payment with outlier"),
    RTC_12("12", "Blend Year 3 - 40% facility rate plus 60% normal DRG payment without outlier"),
    RTC_13("13", "Blend Year 3 - 40% facility rate plus 60% normal DRG payment with outlier"),
    RTC_14("14", "Blend Year 3 - 40% facility rate plus 60% short stay payment without outlier"),
    RTC_15("15", "Blend Year 3 - 40% facility rate plus 60% short stay payment with outlier"),
    RTC_16("16", "Blend Year 4 - 20% facility rate plus 80% normal DRG payment without outlier"),
    RTC_17("17", "Blend Year 4 - 20% facility rate plus 80% normal DRG payment with outlier"),
    RTC_18("18", "Blend Year 4 - 20% facility rate plus 80% short stay payment without outlier"),
    RTC_19("19", "Blend Year 4 - 20% facility rate plus 80% short stay payment with outlier"),
    RTC_20("20", "Short stay payment based on estimated cost without outlier"),
    RTC_21("21", "Short stay payment based on LTC-DRG per diem without outlier"),
    RTC_22("22", "Short stay payment based on blend of LTC-DRG per diem and IPPS comparable amount without outlier"),
    RTC_24("24", "Short stay payment based on LTC-DRG per diem with outlier"),
    RTC_25("25", "Short stay payment based on blend of LTC-DRG per diem and IPPS comparable amount with outlier"),
    RTC_26("26", "Short stay payment based on IPPS-comparable threshold without outlier"),
    RTC_27("27", "Short stay payment based on IPPS-comparable threshold with outlier"),

    // --- Codes 50-99: Why the bill was not paid ---
    RTC_50("50", "Provider specific rate or COLA not numeric"),
    RTC_51("51", "Provider record terminated"),
    RTC_52("52", "Invalid wage index"),
    RTC_53("53", "Waiver state - not calculated by PPS"),
    RTC_54("54", "DRG on claim not found in table"),
    RTC_55("55", "Discharge date before provider effective start date or CBSA effective start date for PPS"),
    RTC_56("56", "Invalid length of stay"),
    RTC_58("58", "Total covered charges not numeric"),
    RTC_59("59", "Provider specific record not found"),
    RTC_60("60", "CBSA wage index record not found"),
    RTC_61("61", "Lifetime reserve days not numeric or bill LTR days greater than 60"),
    RTC_62("62", "Invalid number of covered days or bill LTR days greater than covered days"),
    RTC_65("65", "Operating cost-to-charge ratio not numeric"),
    RTC_67("67", "Cost outlier with LOS greater than covered days or cost outlier threshold calculation error"),
    RTC_68("68", "Provider specific state code invalid"),
    RTC_72("72", "Invalid blend indicator (not 1 through 5)"),
    RTC_73("73", "Discharged before provider fiscal year begin"),
    RTC_74("74", "Provider fiscal year begin date before 10/01/2002"),
    RTC_98("98", "Cannot process bill older than five years");

    private final String code;
    private final String description;

    ReturnCode(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    /**
     * Look up a ReturnCode by its 2-digit code string.
     *
     * @param code the 2-digit return code (e.g., "00", "54")
     * @return the matching ReturnCode, or null if not found
     */
    public static ReturnCode fromCode(String code) {
        for (ReturnCode rc : values()) {
            if (rc.code.equals(code)) {
                return rc;
            }
        }
        return null;
    }

    /**
     * Returns whether this return code indicates the bill was paid (codes 00-49).
     */
    public boolean isPaid() {
        int numericCode = Integer.parseInt(code);
        return numericCode >= 0 && numericCode <= 49;
    }

    /**
     * Returns whether this return code indicates the bill was not paid (codes 50-99).
     */
    public boolean isError() {
        int numericCode = Integer.parseInt(code);
        return numericCode >= 50;
    }
}
