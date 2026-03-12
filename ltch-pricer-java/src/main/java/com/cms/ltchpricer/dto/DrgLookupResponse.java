package com.cms.ltchpricer.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 * DRG lookup response DTO for both IPPS and LTCH DRG data.
 */
@Schema(description = "Combined DRG lookup response containing both IPPS and LTCH DRG data for a given fiscal year")
public class DrgLookupResponse {

    @Schema(description = "Fiscal year", example = "2014")
    private Integer fiscalYear;

    @Schema(description = "DRG code", example = "189")
    private String drgCode;

    // IPPS DRG fields
    @Schema(description = "IPPS DRG weight PIC 9(02)V9(04)", example = "0.7377")
    private BigDecimal ippsDrgWeight;

    @Schema(description = "IPPS geometric mean LOS PIC 9(02)V9(01)", example = "1.9")
    private BigDecimal ippsGeometricMeanLos;

    @Schema(description = "IPPS arithmetic mean LOS PIC 9(02)V9(01)", example = "5.0")
    private BigDecimal ippsArithmeticMeanLos;

    @Schema(description = "IPPS DRG description", example = "PULMONARY EDEMA & RESP FAI")
    private String ippsDescription;

    @Schema(description = "Post-acute care flag", example = "Y")
    private String postAcuteCare;

    @Schema(description = "Special post-acute care flag", example = " ")
    private String specialPac;

    @Schema(description = "Low trim flag", example = " ")
    private String lowTrim;

    // LTCH DRG fields
    @Schema(description = "LTCH relative weight PIC 9(1)V9(4)", example = "0.9161")
    private BigDecimal ltchRelativeWeight;

    @Schema(description = "LTCH average LOS PIC 9(2)V9(1)", example = "21.6")
    private BigDecimal ltchAverageLos;

    @Schema(description = "LTCH IPPS comparable threshold PIC 9(3)V9(1)", example = "8.0")
    private BigDecimal ltchIppsThreshold;

    public DrgLookupResponse() {
    }

    // --- Getters and Setters ---

    public Integer getFiscalYear() {
        return fiscalYear;
    }

    public void setFiscalYear(Integer fiscalYear) {
        this.fiscalYear = fiscalYear;
    }

    public String getDrgCode() {
        return drgCode;
    }

    public void setDrgCode(String drgCode) {
        this.drgCode = drgCode;
    }

    public BigDecimal getIppsDrgWeight() {
        return ippsDrgWeight;
    }

    public void setIppsDrgWeight(BigDecimal ippsDrgWeight) {
        this.ippsDrgWeight = ippsDrgWeight;
    }

    public BigDecimal getIppsGeometricMeanLos() {
        return ippsGeometricMeanLos;
    }

    public void setIppsGeometricMeanLos(BigDecimal ippsGeometricMeanLos) {
        this.ippsGeometricMeanLos = ippsGeometricMeanLos;
    }

    public BigDecimal getIppsArithmeticMeanLos() {
        return ippsArithmeticMeanLos;
    }

    public void setIppsArithmeticMeanLos(BigDecimal ippsArithmeticMeanLos) {
        this.ippsArithmeticMeanLos = ippsArithmeticMeanLos;
    }

    public String getIppsDescription() {
        return ippsDescription;
    }

    public void setIppsDescription(String ippsDescription) {
        this.ippsDescription = ippsDescription;
    }

    public String getPostAcuteCare() {
        return postAcuteCare;
    }

    public void setPostAcuteCare(String postAcuteCare) {
        this.postAcuteCare = postAcuteCare;
    }

    public String getSpecialPac() {
        return specialPac;
    }

    public void setSpecialPac(String specialPac) {
        this.specialPac = specialPac;
    }

    public String getLowTrim() {
        return lowTrim;
    }

    public void setLowTrim(String lowTrim) {
        this.lowTrim = lowTrim;
    }

    public BigDecimal getLtchRelativeWeight() {
        return ltchRelativeWeight;
    }

    public void setLtchRelativeWeight(BigDecimal ltchRelativeWeight) {
        this.ltchRelativeWeight = ltchRelativeWeight;
    }

    public BigDecimal getLtchAverageLos() {
        return ltchAverageLos;
    }

    public void setLtchAverageLos(BigDecimal ltchAverageLos) {
        this.ltchAverageLos = ltchAverageLos;
    }

    public BigDecimal getLtchIppsThreshold() {
        return ltchIppsThreshold;
    }

    public void setLtchIppsThreshold(BigDecimal ltchIppsThreshold) {
        this.ltchIppsThreshold = ltchIppsThreshold;
    }
}
