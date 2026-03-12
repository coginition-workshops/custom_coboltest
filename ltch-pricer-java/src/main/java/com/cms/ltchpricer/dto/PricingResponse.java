package com.cms.ltchpricer.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 * Pricing response DTO containing all PPS output fields.
 * Maps to PPS-DATA-ALL in LTCAL141 (lines 416-451) plus human-readable return code message.
 */
@Schema(description = "LTCH PPS pricing result. All fields map to COBOL PPS-DATA-ALL structure.")
public class PricingResponse {

    // --- Return code info ---
    @Schema(description = "2-digit return code (PPS-RTC)", example = "00")
    private String returnCode;

    @Schema(description = "Human-readable description of the return code", example = "Normal DRG payment without outlier")
    private String returnCodeMessage;

    @Schema(description = "Whether the bill was paid (return code 00-49)", example = "true")
    private Boolean paid;

    // --- PPS-CHRG-THRESHOLD ---
    @Schema(description = "Charge threshold (PPS-CHRG-THRESHOLD) PIC 9(07)V9(02)", example = "125000.00")
    private BigDecimal chargeThreshold;

    // --- PPS-DATA fields ---
    @Schema(description = "MSA code (PPS-MSA) PIC X(04)", example = "5600")
    private String msa;

    @Schema(description = "Wage index used (PPS-WAGE-INDEX) PIC 9(02)V9(04)", example = "1.0234")
    private BigDecimal wageIndex;

    @Schema(description = "Average LOS from LTCH DRG table (PPS-AVG-LOS) PIC 9(02)V9(01)", example = "21.6")
    private BigDecimal avgLos;

    @Schema(description = "Relative weight from LTCH DRG table (PPS-RELATIVE-WGT) PIC 9(01)V9(04)", example = "0.9161")
    private BigDecimal relativeWeight;

    @Schema(description = "Outlier payment amount (PPS-OUTLIER-PAY-AMT) PIC 9(07)V9(02)", example = "0.00")
    private BigDecimal outlierPayAmt;

    @Schema(description = "Length of stay used in calculation (PPS-LOS) PIC 9(03)", example = "25")
    private Integer los;

    @Schema(description = "DRG-adjusted payment amount (PPS-DRG-ADJ-PAY-AMT) PIC 9(07)V9(02)", example = "37200.50")
    private BigDecimal drgAdjPayAmt;

    @Schema(description = "Federal payment amount (PPS-FED-PAY-AMT) PIC 9(07)V9(02)", example = "37200.50")
    private BigDecimal fedPayAmt;

    @Schema(description = "Final payment amount (PPS-FINAL-PAY-AMT) PIC 9(07)V9(02)", example = "37200.50")
    private BigDecimal finalPayAmt;

    @Schema(description = "Facility costs (PPS-FAC-COSTS) PIC 9(07)V9(02)", example = "43750.00")
    private BigDecimal facCosts;

    @Schema(description = "New facility-specific rate (PPS-NEW-FAC-SPEC-RATE) PIC 9(07)V9(02)", example = "40607.31")
    private BigDecimal newFacSpecRate;

    @Schema(description = "Outlier threshold amount (PPS-OUTLIER-THRESHOLD) PIC 9(07)V9(02)", example = "50514.00")
    private BigDecimal outlierThreshold;

    @Schema(description = "Submitted DRG code (PPS-SUBM-DRG-CODE) PIC X(03)", example = "189")
    private String submDrgCode;

    @Schema(description = "Calculation version code (PPS-CALC-VERS-CD) PIC X(05)", example = "V14.1")
    private String calcVersCd;

    @Schema(description = "Regular days used (PPS-REG-DAYS-USED) PIC 9(03)", example = "25")
    private Integer regDaysUsed;

    @Schema(description = "Lifetime reserve days used (PPS-LTR-DAYS-USED) PIC 9(03)", example = "0")
    private Integer ltrDaysUsed;

    @Schema(description = "Blend year indicator (PPS-BLEND-YEAR) PIC 9(01)", example = "5")
    private Integer blendYear;

    @Schema(description = "COLA value (PPS-COLA) PIC 9(01)V9(03)", example = "1.000")
    private BigDecimal cola;

    // --- PPS-OTHER-DATA fields ---
    @Schema(description = "National labor percentage (PPS-NAT-LABOR-PCT) PIC 9(01)V9(05)", example = "0.62537")
    private BigDecimal natLaborPct;

    @Schema(description = "National non-labor percentage (PPS-NAT-NONLABOR-PCT) PIC 9(01)V9(05)", example = "0.37463")
    private BigDecimal natNonlaborPct;

    @Schema(description = "Standard federal rate (PPS-STD-FED-RATE) PIC 9(05)V9(02)", example = "40607.31")
    private BigDecimal stdFedRate;

    @Schema(description = "Budget neutrality rate (PPS-BDGT-NEUT-RATE) PIC 9(01)V9(03)", example = "1.000")
    private BigDecimal bdgtNeutRate;

    @Schema(description = "IPPS comparable threshold (PPS-IPTHRESH) PIC 9(03)V9(01)", example = "8.0")
    private BigDecimal ippsThreshold;

    // --- PPS-PC-DATA fields ---
    @Schema(description = "Cost outlier indicator (PPS-COT-IND) PIC X(01)", example = " ")
    private String cotInd;

    @Schema(description = "PC indicator (H-PC-IND) PIC X(02)", example = "  ")
    private String pcInd;

    // --- CBSA ---
    @Schema(description = "CBSA code (PPS-CBSA) PIC X(05)", example = "33100")
    private String cbsa;

    public PricingResponse() {
    }

    // --- Getters and Setters ---

    public String getReturnCode() {
        return returnCode;
    }

    public void setReturnCode(String returnCode) {
        this.returnCode = returnCode;
    }

    public String getReturnCodeMessage() {
        return returnCodeMessage;
    }

    public void setReturnCodeMessage(String returnCodeMessage) {
        this.returnCodeMessage = returnCodeMessage;
    }

    public Boolean getPaid() {
        return paid;
    }

    public void setPaid(Boolean paid) {
        this.paid = paid;
    }

    public BigDecimal getChargeThreshold() {
        return chargeThreshold;
    }

    public void setChargeThreshold(BigDecimal chargeThreshold) {
        this.chargeThreshold = chargeThreshold;
    }

    public String getMsa() {
        return msa;
    }

    public void setMsa(String msa) {
        this.msa = msa;
    }

    public BigDecimal getWageIndex() {
        return wageIndex;
    }

    public void setWageIndex(BigDecimal wageIndex) {
        this.wageIndex = wageIndex;
    }

    public BigDecimal getAvgLos() {
        return avgLos;
    }

    public void setAvgLos(BigDecimal avgLos) {
        this.avgLos = avgLos;
    }

    public BigDecimal getRelativeWeight() {
        return relativeWeight;
    }

    public void setRelativeWeight(BigDecimal relativeWeight) {
        this.relativeWeight = relativeWeight;
    }

    public BigDecimal getOutlierPayAmt() {
        return outlierPayAmt;
    }

    public void setOutlierPayAmt(BigDecimal outlierPayAmt) {
        this.outlierPayAmt = outlierPayAmt;
    }

    public Integer getLos() {
        return los;
    }

    public void setLos(Integer los) {
        this.los = los;
    }

    public BigDecimal getDrgAdjPayAmt() {
        return drgAdjPayAmt;
    }

    public void setDrgAdjPayAmt(BigDecimal drgAdjPayAmt) {
        this.drgAdjPayAmt = drgAdjPayAmt;
    }

    public BigDecimal getFedPayAmt() {
        return fedPayAmt;
    }

    public void setFedPayAmt(BigDecimal fedPayAmt) {
        this.fedPayAmt = fedPayAmt;
    }

    public BigDecimal getFinalPayAmt() {
        return finalPayAmt;
    }

    public void setFinalPayAmt(BigDecimal finalPayAmt) {
        this.finalPayAmt = finalPayAmt;
    }

    public BigDecimal getFacCosts() {
        return facCosts;
    }

    public void setFacCosts(BigDecimal facCosts) {
        this.facCosts = facCosts;
    }

    public BigDecimal getNewFacSpecRate() {
        return newFacSpecRate;
    }

    public void setNewFacSpecRate(BigDecimal newFacSpecRate) {
        this.newFacSpecRate = newFacSpecRate;
    }

    public BigDecimal getOutlierThreshold() {
        return outlierThreshold;
    }

    public void setOutlierThreshold(BigDecimal outlierThreshold) {
        this.outlierThreshold = outlierThreshold;
    }

    public String getSubmDrgCode() {
        return submDrgCode;
    }

    public void setSubmDrgCode(String submDrgCode) {
        this.submDrgCode = submDrgCode;
    }

    public String getCalcVersCd() {
        return calcVersCd;
    }

    public void setCalcVersCd(String calcVersCd) {
        this.calcVersCd = calcVersCd;
    }

    public Integer getRegDaysUsed() {
        return regDaysUsed;
    }

    public void setRegDaysUsed(Integer regDaysUsed) {
        this.regDaysUsed = regDaysUsed;
    }

    public Integer getLtrDaysUsed() {
        return ltrDaysUsed;
    }

    public void setLtrDaysUsed(Integer ltrDaysUsed) {
        this.ltrDaysUsed = ltrDaysUsed;
    }

    public Integer getBlendYear() {
        return blendYear;
    }

    public void setBlendYear(Integer blendYear) {
        this.blendYear = blendYear;
    }

    public BigDecimal getCola() {
        return cola;
    }

    public void setCola(BigDecimal cola) {
        this.cola = cola;
    }

    public BigDecimal getNatLaborPct() {
        return natLaborPct;
    }

    public void setNatLaborPct(BigDecimal natLaborPct) {
        this.natLaborPct = natLaborPct;
    }

    public BigDecimal getNatNonlaborPct() {
        return natNonlaborPct;
    }

    public void setNatNonlaborPct(BigDecimal natNonlaborPct) {
        this.natNonlaborPct = natNonlaborPct;
    }

    public BigDecimal getStdFedRate() {
        return stdFedRate;
    }

    public void setStdFedRate(BigDecimal stdFedRate) {
        this.stdFedRate = stdFedRate;
    }

    public BigDecimal getBdgtNeutRate() {
        return bdgtNeutRate;
    }

    public void setBdgtNeutRate(BigDecimal bdgtNeutRate) {
        this.bdgtNeutRate = bdgtNeutRate;
    }

    public BigDecimal getIppsThreshold() {
        return ippsThreshold;
    }

    public void setIppsThreshold(BigDecimal ippsThreshold) {
        this.ippsThreshold = ippsThreshold;
    }

    public String getCotInd() {
        return cotInd;
    }

    public void setCotInd(String cotInd) {
        this.cotInd = cotInd;
    }

    public String getPcInd() {
        return pcInd;
    }

    public void setPcInd(String pcInd) {
        this.pcInd = pcInd;
    }

    public String getCbsa() {
        return cbsa;
    }

    public void setCbsa(String cbsa) {
        this.cbsa = cbsa;
    }
}
