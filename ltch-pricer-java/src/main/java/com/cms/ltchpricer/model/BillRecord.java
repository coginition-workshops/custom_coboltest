package com.cms.ltchpricer.model;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Bill Record value object.
 * Maps to BILL-NEW-DATA in LTCAL141 (lines 268-285).
 * Not a JPA entity — used as a transient data structure for pricing input.
 */
@Schema(description = "Bill record input data, maps to COBOL BILL-NEW-DATA (LTCAL141 lines 268-285)")
public class BillRecord {

    @Schema(description = "National Provider Identifier (B-NPI10) PIC X(10)", example = "1234567890")
    private String npi;

    @Schema(description = "6-character provider number (B-PROVIDER-NO) PIC X(06)", example = "012012")
    private String providerNo;

    @Schema(description = "Patient discharge status code (B-PATIENT-STATUS) PIC X(02)", example = "01")
    private String patientStatus;

    @Schema(description = "DRG code (B-DRG-CODE) PIC 9(03)", example = "189")
    private Integer drgCode;

    @Schema(description = "Length of stay in days (B-LOS) PIC 9(03)", example = "25")
    private Integer los;

    @Schema(description = "Covered days (B-COV-DAYS) PIC 9(03)", example = "25")
    private Integer covDays;

    @Schema(description = "Lifetime reserve days (B-LTR-DAYS) PIC 9(02)", example = "0")
    private Integer ltrDays;

    @Schema(description = "Discharge date (B-DISCHARGE-DATE) PIC 9(08) CCYYMMDD", example = "2014-03-15")
    private LocalDate dischargeDate;

    @Schema(description = "Total covered charges (B-COV-CHARGES) PIC 9(07)V9(02)", example = "125000.00")
    private BigDecimal covCharges;

    @Schema(description = "Special payment indicator (B-SPEC-PAY-IND) PIC X(01)", example = " ")
    private String specPayInd;

    public BillRecord() {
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

    public Integer getCovDays() {
        return covDays;
    }

    public void setCovDays(Integer covDays) {
        this.covDays = covDays;
    }

    public Integer getLtrDays() {
        return ltrDays;
    }

    public void setLtrDays(Integer ltrDays) {
        this.ltrDays = ltrDays;
    }

    public LocalDate getDischargeDate() {
        return dischargeDate;
    }

    public void setDischargeDate(LocalDate dischargeDate) {
        this.dischargeDate = dischargeDate;
    }

    public BigDecimal getCovCharges() {
        return covCharges;
    }

    public void setCovCharges(BigDecimal covCharges) {
        this.covCharges = covCharges;
    }

    public String getSpecPayInd() {
        return specPayInd;
    }

    public void setSpecPayInd(String specPayInd) {
        this.specPayInd = specPayInd;
    }
}
