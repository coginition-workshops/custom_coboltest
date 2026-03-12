package com.cms.ltchpricer.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;

/**
 * PPS Result entity.
 * Maps to PPS-DATA-ALL in LTCAL141 (lines 416-451), plus audit fields.
 */
@Entity
@Table(name = "pricing_result")
@Schema(description = "Pricing calculation result, maps to COBOL PPS-DATA-ALL (LTCAL141 lines 416-451)")
public class PpsResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // PPS-RTC (line 417)
    @Column(name = "return_code", nullable = false, length = 2)
    @Schema(description = "Return code (PPS-RTC) PIC 9(02): 00-49=paid, 50-99=not paid", example = "00")
    private String returnCode;

    // PPS-CHRG-THRESHOLD (line 418)
    @Column(name = "charge_threshold", precision = 9, scale = 2)
    @Schema(description = "Charge threshold (PPS-CHRG-THRESHOLD) PIC 9(07)V9(02)", example = "125000.00")
    private BigDecimal chargeThreshold;

    // PPS-DATA (lines 419-438)
    @Column(name = "msa", length = 4)
    @Schema(description = "MSA code (PPS-MSA) PIC X(04)", example = "5600")
    private String msa;

    @Column(name = "wage_index", precision = 6, scale = 4)
    @Schema(description = "Wage index used (PPS-WAGE-INDEX) PIC 9(02)V9(04)", example = "1.0234")
    private BigDecimal wageIndex;

    @Column(name = "avg_los", precision = 3, scale = 1)
    @Schema(description = "Average LOS from LTCH DRG (PPS-AVG-LOS) PIC 9(02)V9(01)", example = "21.6")
    private BigDecimal avgLos;

    @Column(name = "relative_weight", precision = 5, scale = 4)
    @Schema(description = "Relative weight from LTCH DRG (PPS-RELATIVE-WGT) PIC 9(01)V9(04)", example = "0.9161")
    private BigDecimal relativeWeight;

    @Column(name = "outlier_pay_amt", precision = 9, scale = 2)
    @Schema(description = "Outlier payment amount (PPS-OUTLIER-PAY-AMT) PIC 9(07)V9(02)", example = "0.00")
    private BigDecimal outlierPayAmt;

    @Column(name = "los")
    @Schema(description = "Length of stay used (PPS-LOS) PIC 9(03)", example = "25")
    private Integer los;

    @Column(name = "drg_adj_pay_amt", precision = 9, scale = 2)
    @Schema(description = "DRG-adjusted payment amount (PPS-DRG-ADJ-PAY-AMT) PIC 9(07)V9(02)", example = "37200.50")
    private BigDecimal drgAdjPayAmt;

    @Column(name = "fed_pay_amt", precision = 9, scale = 2)
    @Schema(description = "Federal payment amount (PPS-FED-PAY-AMT) PIC 9(07)V9(02)", example = "37200.50")
    private BigDecimal fedPayAmt;

    @Column(name = "final_pay_amt", precision = 9, scale = 2)
    @Schema(description = "Final payment amount (PPS-FINAL-PAY-AMT) PIC 9(07)V9(02)", example = "37200.50")
    private BigDecimal finalPayAmt;

    @Column(name = "fac_costs", precision = 9, scale = 2)
    @Schema(description = "Facility costs (PPS-FAC-COSTS) PIC 9(07)V9(02)", example = "43750.00")
    private BigDecimal facCosts;

    @Column(name = "new_fac_spec_rate", precision = 9, scale = 2)
    @Schema(description = "New facility-specific rate (PPS-NEW-FAC-SPEC-RATE) PIC 9(07)V9(02)", example = "40607.31")
    private BigDecimal newFacSpecRate;

    @Column(name = "outlier_threshold", precision = 9, scale = 2)
    @Schema(description = "Outlier threshold amount (PPS-OUTLIER-THRESHOLD) PIC 9(07)V9(02)", example = "50514.00")
    private BigDecimal outlierThreshold;

    @Column(name = "subm_drg_code", length = 3)
    @Schema(description = "Submitted DRG code (PPS-SUBM-DRG-CODE) PIC X(03)", example = "189")
    private String submDrgCode;

    @Column(name = "calc_vers_cd", length = 5)
    @Schema(description = "Calculation version code (PPS-CALC-VERS-CD) PIC X(05)", example = "V14.1")
    private String calcVersCd;

    @Column(name = "reg_days_used")
    @Schema(description = "Regular days used (PPS-REG-DAYS-USED) PIC 9(03)", example = "25")
    private Integer regDaysUsed;

    @Column(name = "ltr_days_used")
    @Schema(description = "Lifetime reserve days used (PPS-LTR-DAYS-USED) PIC 9(03)", example = "0")
    private Integer ltrDaysUsed;

    @Column(name = "blend_year")
    @Schema(description = "Blend year indicator (PPS-BLEND-YEAR) PIC 9(01): 0-5", example = "5")
    private Integer blendYear;

    @Column(name = "cola_value", precision = 4, scale = 3)
    @Schema(description = "COLA value (PPS-COLA) PIC 9(01)V9(03)", example = "1.000")
    private BigDecimal colaValue;

    // PPS-OTHER-DATA (lines 439-445)
    @Column(name = "nat_labor_pct", precision = 6, scale = 5)
    @Schema(description = "National labor percentage (PPS-NAT-LABOR-PCT) PIC 9(01)V9(05)", example = "0.62537")
    private BigDecimal natLaborPct;

    @Column(name = "nat_nonlabor_pct", precision = 6, scale = 5)
    @Schema(description = "National non-labor percentage (PPS-NAT-NONLABOR-PCT) PIC 9(01)V9(05)", example = "0.37463")
    private BigDecimal natNonlaborPct;

    @Column(name = "std_fed_rate", precision = 7, scale = 2)
    @Schema(description = "Standard federal rate (PPS-STD-FED-RATE) PIC 9(05)V9(02)", example = "40607.31")
    private BigDecimal stdFedRate;

    @Column(name = "bdgt_neut_rate", precision = 4, scale = 3)
    @Schema(description = "Budget neutrality rate (PPS-BDGT-NEUT-RATE) PIC 9(01)V9(03)", example = "1.000")
    private BigDecimal bdgtNeutRate;

    @Column(name = "ipps_threshold", precision = 4, scale = 1)
    @Schema(description = "IPPS comparable threshold (PPS-IPTHRESH) PIC 9(03)V9(01)", example = "8.0")
    private BigDecimal ippsThreshold;

    // PPS-PC-DATA (lines 446-450)
    @Column(name = "cot_ind", length = 1)
    @Schema(description = "Cost outlier indicator (PPS-COT-IND) PIC X(01)", example = " ")
    private String cotInd;

    @Column(name = "pc_ind", length = 2)
    @Schema(description = "PC indicator (H-PC-IND) PIC X(02): 'PC' for PC pricer", example = "  ")
    private String pcInd;

    // CBSA (line 452)
    @Column(name = "cbsa", length = 5)
    @Schema(description = "CBSA code (PPS-CBSA) PIC X(05)", example = "33100")
    private String cbsa;

    // Audit fields
    @Column(name = "provider_no", length = 6)
    @Schema(description = "Provider number from the input bill")
    private String providerNo;

    @Column(name = "drg_code", length = 3)
    @Schema(description = "DRG code from the input bill")
    private String drgCode;

    @Column(name = "discharge_date")
    @Schema(description = "Discharge date from the input bill")
    private LocalDate dischargeDate;

    @Column(name = "created_at", nullable = false)
    @Schema(description = "Record creation timestamp")
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    @Schema(description = "Record last update timestamp")
    private OffsetDateTime updatedAt;

    public PpsResult() {
    }

    // --- Getters and Setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReturnCode() {
        return returnCode;
    }

    public void setReturnCode(String returnCode) {
        this.returnCode = returnCode;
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

    public BigDecimal getColaValue() {
        return colaValue;
    }

    public void setColaValue(BigDecimal colaValue) {
        this.colaValue = colaValue;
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

    public String getProviderNo() {
        return providerNo;
    }

    public void setProviderNo(String providerNo) {
        this.providerNo = providerNo;
    }

    public String getDrgCode() {
        return drgCode;
    }

    public void setDrgCode(String drgCode) {
        this.drgCode = drgCode;
    }

    public LocalDate getDischargeDate() {
        return dischargeDate;
    }

    public void setDischargeDate(LocalDate dischargeDate) {
        this.dischargeDate = dischargeDate;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
