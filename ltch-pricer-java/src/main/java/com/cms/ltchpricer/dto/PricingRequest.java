package com.cms.ltchpricer.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Pricing request DTO containing bill input fields.
 * Maps to BILL-NEW-DATA in LTCAL141 (lines 268-285).
 */
@Schema(description = "LTCH PPS pricing request. All fields map to COBOL BILL-NEW-DATA structure.")
public class PricingRequest {

    @Schema(description = "National Provider Identifier (10 characters)", example = "1234567890", requiredMode = Schema.RequiredMode.REQUIRED)
    private String npi;

    @Schema(description = "6-character CMS provider number (B-PROVIDER-NO)", example = "012012", requiredMode = Schema.RequiredMode.REQUIRED)
    private String providerNo;

    @Schema(description = "Patient discharge status code (B-PATIENT-STATUS)", example = "01", requiredMode = Schema.RequiredMode.REQUIRED)
    private String patientStatus;

    @Schema(description = "DRG code assigned to the claim (B-DRG-CODE) PIC 9(03)", example = "189", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer drgCode;

    @Schema(description = "Actual length of stay in days (B-LOS) PIC 9(03)", example = "25", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer los;

    @Schema(description = "Number of covered days (B-COV-DAYS) PIC 9(03)", example = "25", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer coveredDays;

    @Schema(description = "Lifetime reserve days used (B-LTR-DAYS) PIC 9(02)", example = "0")
    private Integer lifetimeReserveDays;

    @Schema(description = "Patient discharge date (B-DISCHARGE-DATE)", example = "2014-03-15", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDate dischargeDate;

    @Schema(description = "Total covered charges (B-COV-CHARGES) PIC 9(07)V9(02)", example = "125000.00", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal coveredCharges;

    @Schema(description = "Special payment indicator (B-SPEC-PAY-IND) PIC X(01): blank or value", example = " ")
    private String specialPayIndicator;

    public PricingRequest() {
    }

    public String getNpi() {
        return npi;
    }

    public void setNpi(String npi) {
        this.npi = npi;
    }

    public String getProviderNo() {
        return providerNo;
    }

    public void setProviderNo(String providerNo) {
        this.providerNo = providerNo;
    }

    public String getPatientStatus() {
        return patientStatus;
    }

    public void setPatientStatus(String patientStatus) {
        this.patientStatus = patientStatus;
    }

    public Integer getDrgCode() {
        return drgCode;
    }

    public void setDrgCode(Integer drgCode) {
        this.drgCode = drgCode;
    }

    public Integer getLos() {
        return los;
    }

    public void setLos(Integer los) {
        this.los = los;
    }

    public Integer getCoveredDays() {
        return coveredDays;
    }

    public void setCoveredDays(Integer coveredDays) {
        this.coveredDays = coveredDays;
    }

    public Integer getLifetimeReserveDays() {
        return lifetimeReserveDays;
    }

    public void setLifetimeReserveDays(Integer lifetimeReserveDays) {
        this.lifetimeReserveDays = lifetimeReserveDays;
    }

    public LocalDate getDischargeDate() {
        return dischargeDate;
    }

    public void setDischargeDate(LocalDate dischargeDate) {
        this.dischargeDate = dischargeDate;
    }

    public BigDecimal getCoveredCharges() {
        return coveredCharges;
    }

    public void setCoveredCharges(BigDecimal coveredCharges) {
        this.coveredCharges = coveredCharges;
    }

    public String getSpecialPayIndicator() {
        return specialPayIndicator;
    }

    public void setSpecialPayIndicator(String specialPayIndicator) {
        this.specialPayIndicator = specialPayIndicator;
    }
}
