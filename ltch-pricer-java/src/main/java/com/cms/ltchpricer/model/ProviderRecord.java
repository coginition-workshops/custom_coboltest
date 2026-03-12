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

/**
 * Provider Record entity.
 * Maps to PROV-NEW-HOLD in LTCAL141 (lines 472-570).
 */
@Entity
@Table(name = "provider")
@Schema(description = "Provider-specific file record, maps to COBOL PROV-NEW-HOLD (LTCAL141 lines 472-570)")
public class ProviderRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // P-NEW-NPI10 (lines 474-476)
    @Column(name = "npi", length = 10)
    @Schema(description = "National Provider Identifier (P-NEW-NPI10) PIC X(10)", example = "1234567890")
    private String npi;

    // P-NEW-PROVIDER-NO (lines 477-479)
    @Column(name = "provider_no", nullable = false, length = 6)
    @Schema(description = "Provider number (P-NEW-PROVIDER-NO) PIC X(06)", example = "012012")
    private String providerNo;

    @Column(name = "state_code", nullable = false, length = 2)
    @Schema(description = "State code (P-NEW-STATE) PIC 9(02)", example = "05")
    private String stateCode;

    // P-NEW-DATE-DATA (lines 480-500)
    @Column(name = "eff_date")
    @Schema(description = "Provider effective date (P-NEW-EFF-DATE) PIC 9(08)", example = "2013-10-01")
    private LocalDate effDate;

    @Column(name = "fy_begin_date")
    @Schema(description = "Fiscal year begin date (P-NEW-FY-BEGIN-DATE) PIC 9(08)", example = "2013-10-01")
    private LocalDate fyBeginDate;

    @Column(name = "report_date")
    @Schema(description = "Report date (P-NEW-REPORT-DATE) PIC 9(08)", example = "2014-09-30")
    private LocalDate reportDate;

    @Column(name = "termination_date")
    @Schema(description = "Termination date (P-NEW-TERMINATION-DATE) PIC 9(08)", example = "9999-12-31")
    private LocalDate terminationDate;

    // Lines 501-524
    @Column(name = "waiver_code", length = 1)
    @Schema(description = "Waiver state indicator (P-NEW-WAIVER-CODE) PIC X(01): 'Y' = waiver state", example = " ")
    private String waiverCode;

    @Column(name = "intermediary_no")
    @Schema(description = "Intermediary number (P-NEW-INTER-NO) PIC 9(05)", example = "12345")
    private Integer intermediaryNo;

    @Column(name = "provider_type", length = 2)
    @Schema(description = "Provider type (P-NEW-PROVIDER-TYPE) PIC X(02)", example = "20")
    private String providerType;

    @Column(name = "current_census_div")
    @Schema(description = "Current census division (P-NEW-CURRENT-CENSUS-DIV) PIC 9(01)", example = "5")
    private Integer currentCensusDiv;

    // P-NEW-MSA-DATA (lines 508-520)
    @Column(name = "chg_code_index", length = 1)
    @Schema(description = "Change code index (P-NEW-CHG-CODE-INDEX) PIC X", example = " ")
    private String chgCodeIndex;

    @Column(name = "geo_loc_msa", length = 4)
    @Schema(description = "Geographic location MSA (P-NEW-GEO-LOC-MSAX) PIC X(04)", example = "5600")
    private String geoLocMsa;

    @Column(name = "wage_index_loc_msa", length = 4)
    @Schema(description = "Wage index location MSA (P-NEW-WAGE-INDEX-LOC-MSA) PIC X(04)", example = "5600")
    private String wageIndexLocMsa;

    @Column(name = "stand_amt_loc_msa", length = 4)
    @Schema(description = "Standard amount location MSA (P-NEW-STAND-AMT-LOC-MSA) PIC X(04)", example = "5600")
    private String standAmtLocMsa;

    // Lines 521-525
    @Column(name = "sol_com_dep_hosp_yr", length = 2)
    @Schema(description = "Sole community/dependent hospital year (P-NEW-SOL-COM-DEP-HOSP-YR) PIC XX")
    private String solComDepHospYr;

    @Column(name = "lugar", length = 1)
    @Schema(description = "Lugar indicator (P-NEW-LUGAR) PIC X")
    private String lugar;

    @Column(name = "temp_relief_ind", length = 1)
    @Schema(description = "Temporary relief indicator (P-NEW-TEMP-RELIEF-IND) PIC X")
    private String tempReliefInd;

    @Column(name = "fed_pps_blend_ind", length = 1)
    @Schema(description = "Federal PPS blend indicator (P-NEW-FED-PPS-BLEND-IND) PIC X")
    private String fedPpsBlendInd;

    // PROV-NEWREC-HOLD2 / P-NEW-VARIABLES (lines 527-539)
    @Column(name = "fac_spec_rate", precision = 7, scale = 2)
    @Schema(description = "Facility-specific rate (P-NEW-FAC-SPEC-RATE) PIC 9(05)V9(02)", example = "40607.31")
    private BigDecimal facSpecRate;

    @Column(name = "cola", precision = 4, scale = 3)
    @Schema(description = "Cost of living adjustment (P-NEW-COLA) PIC 9(01)V9(03)", example = "1.000")
    private BigDecimal cola;

    @Column(name = "intern_ratio", precision = 5, scale = 4)
    @Schema(description = "Intern-to-bed ratio (P-NEW-INTERN-RATIO) PIC 9(01)V9(04)", example = "0.0000")
    private BigDecimal internRatio;

    @Column(name = "bed_size")
    @Schema(description = "Number of beds (P-NEW-BED-SIZE) PIC 9(05)", example = "100")
    private Integer bedSize;

    @Column(name = "oper_cstchg_ratio", precision = 4, scale = 3)
    @Schema(description = "Operating cost-to-charge ratio (P-NEW-OPER-CSTCHG-RATIO) PIC 9(01)V9(03)", example = "0.350")
    private BigDecimal operCstchgRatio;

    @Column(name = "cmi", precision = 5, scale = 4)
    @Schema(description = "Case mix index (P-NEW-CMI) PIC 9(01)V9(04)", example = "1.2345")
    private BigDecimal cmi;

    @Column(name = "ssi_ratio", precision = 4, scale = 4)
    @Schema(description = "SSI ratio (P-NEW-SSI-RATIO) PIC V9(04)", example = "0.1234")
    private BigDecimal ssiRatio;

    @Column(name = "medicaid_ratio", precision = 4, scale = 4)
    @Schema(description = "Medicaid ratio (P-NEW-MEDICAID-RATIO) PIC V9(04)", example = "0.0567")
    private BigDecimal medicaidRatio;

    @Column(name = "pps_blend_yr_ind")
    @Schema(description = "PPS blend year indicator (P-NEW-PPS-BLEND-YR-IND) PIC 9(01)", example = "5")
    private Integer ppsBlendYrInd;

    @Column(name = "pruf_updte_factor", precision = 6, scale = 5)
    @Schema(description = "PRUF update factor (P-NEW-PRUF-UPDTE-FACTOR) PIC 9(01)V9(05)", example = "1.00000")
    private BigDecimal prufUpdteFactor;

    @Column(name = "dsh_percent", precision = 4, scale = 4)
    @Schema(description = "DSH percentage (P-NEW-DSH-PERCENT) PIC V9(04)", example = "0.0000")
    private BigDecimal dshPercent;

    @Column(name = "fye_date", length = 8)
    @Schema(description = "Fiscal year end date (P-NEW-FYE-DATE) PIC X(08)", example = "20140930")
    private String fyeDate;

    // Lines 540-553
    @Column(name = "special_pay_ind", length = 1)
    @Schema(description = "Special payment indicator (P-NEW-SPECIAL-PAY-IND) PIC X(01)")
    private String specialPayInd;

    @Column(name = "hosp_qual_ind", length = 1)
    @Schema(description = "Hospital quality indicator (P-NEW-HOSP-QUAL-IND) PIC X(01): 1=Full update, 0/blank=Reduced", example = "1")
    private String hospQualInd;

    @Column(name = "geo_loc_cbsa", length = 5)
    @Schema(description = "Geographic location CBSA (P-NEW-GEO-LOC-CBSAX) PIC X(05)", example = "33100")
    private String geoLocCbsa;

    @Column(name = "special_wage_index", precision = 6, scale = 4)
    @Schema(description = "Special wage index (P-NEW-SPECIAL-WAGE-INDEX) PIC 9(02)V9(04)", example = "0.0000")
    private BigDecimal specialWageIndex;

    // PROV-NEWREC-HOLD3 / P-NEW-PASS-AMT-DATA (lines 555-559)
    @Column(name = "pass_amt_capital", precision = 6, scale = 2)
    @Schema(description = "Pass-through amount: capital (P-NEW-PASS-AMT-CAPITAL) PIC 9(04)V99", example = "429.31")
    private BigDecimal passAmtCapital;

    @Column(name = "pass_amt_dir_med_ed", precision = 6, scale = 2)
    @Schema(description = "Pass-through amount: direct medical education (P-NEW-PASS-AMT-DIR-MED-ED) PIC 9(04)V99", example = "0.00")
    private BigDecimal passAmtDirMedEd;

    @Column(name = "pass_amt_organ_acq", precision = 6, scale = 2)
    @Schema(description = "Pass-through amount: organ acquisition (P-NEW-PASS-AMT-ORGAN-ACQ) PIC 9(04)V99", example = "0.00")
    private BigDecimal passAmtOrganAcq;

    @Column(name = "pass_amt_plus_misc", precision = 6, scale = 2)
    @Schema(description = "Pass-through amount: plus miscellaneous (P-NEW-PASS-AMT-PLUS-MISC) PIC 9(04)V99", example = "0.00")
    private BigDecimal passAmtPlusMisc;

    // P-NEW-CAPI-DATA (lines 560-569)
    @Column(name = "capi_pps_pay_code", length = 1)
    @Schema(description = "Capital PPS payment code (P-NEW-CAPI-PPS-PAY-CODE) PIC X")
    private String capiPpsPayCode;

    @Column(name = "capi_hosp_spec_rate", precision = 6, scale = 2)
    @Schema(description = "Capital hospital-specific rate (P-NEW-CAPI-HOSP-SPEC-RATE) PIC 9(04)V99", example = "0.00")
    private BigDecimal capiHospSpecRate;

    @Column(name = "capi_old_harm_rate", precision = 6, scale = 2)
    @Schema(description = "Capital old harmonization rate (P-NEW-CAPI-OLD-HARM-RATE) PIC 9(04)V99", example = "0.00")
    private BigDecimal capiOldHarmRate;

    @Column(name = "capi_new_harm_ratio", precision = 5, scale = 4)
    @Schema(description = "Capital new harmonization ratio (P-NEW-CAPI-NEW-HARM-RATIO) PIC 9(01)V9999", example = "0.0000")
    private BigDecimal capiNewHarmRatio;

    @Column(name = "capi_cstchg_ratio", precision = 4, scale = 3)
    @Schema(description = "Capital cost-to-charge ratio (P-NEW-CAPI-CSTCHG-RATIO) PIC 9V999", example = "0.000")
    private BigDecimal capiCstchgRatio;

    @Column(name = "capi_new_hosp", length = 1)
    @Schema(description = "Capital new hospital flag (P-NEW-CAPI-NEW-HOSP) PIC X")
    private String capiNewHosp;

    @Column(name = "capi_ime", precision = 5, scale = 4)
    @Schema(description = "Capital IME adjustment (P-NEW-CAPI-IME) PIC 9V9999", example = "0.0000")
    private BigDecimal capiIme;

    @Column(name = "capi_exceptions", precision = 6, scale = 2)
    @Schema(description = "Capital exceptions (P-NEW-CAPI-EXCEPTIONS) PIC 9(04)V99", example = "0.00")
    private BigDecimal capiExceptions;

    @Column(name = "val_based_purch_score", precision = 4, scale = 3)
    @Schema(description = "Value-based purchasing score (P-VAL-BASED-PURCH-SCORE) PIC 9V999", example = "0.000")
    private BigDecimal valBasedPurchScore;

    public ProviderRecord() {
    }

    // --- Getters and Setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getStateCode() {
        return stateCode;
    }

    public void setStateCode(String stateCode) {
        this.stateCode = stateCode;
    }

    public LocalDate getEffDate() {
        return effDate;
    }

    public void setEffDate(LocalDate effDate) {
        this.effDate = effDate;
    }

    public LocalDate getFyBeginDate() {
        return fyBeginDate;
    }

    public void setFyBeginDate(LocalDate fyBeginDate) {
        this.fyBeginDate = fyBeginDate;
    }

    public LocalDate getReportDate() {
        return reportDate;
    }

    public void setReportDate(LocalDate reportDate) {
        this.reportDate = reportDate;
    }

    public LocalDate getTerminationDate() {
        return terminationDate;
    }

    public void setTerminationDate(LocalDate terminationDate) {
        this.terminationDate = terminationDate;
    }

    public String getWaiverCode() {
        return waiverCode;
    }

    public void setWaiverCode(String waiverCode) {
        this.waiverCode = waiverCode;
    }

    public Integer getIntermediaryNo() {
        return intermediaryNo;
    }

    public void setIntermediaryNo(Integer intermediaryNo) {
        this.intermediaryNo = intermediaryNo;
    }

    public String getProviderType() {
        return providerType;
    }

    public void setProviderType(String providerType) {
        this.providerType = providerType;
    }

    public Integer getCurrentCensusDiv() {
        return currentCensusDiv;
    }

    public void setCurrentCensusDiv(Integer currentCensusDiv) {
        this.currentCensusDiv = currentCensusDiv;
    }

    public String getChgCodeIndex() {
        return chgCodeIndex;
    }

    public void setChgCodeIndex(String chgCodeIndex) {
        this.chgCodeIndex = chgCodeIndex;
    }

    public String getGeoLocMsa() {
        return geoLocMsa;
    }

    public void setGeoLocMsa(String geoLocMsa) {
        this.geoLocMsa = geoLocMsa;
    }

    public String getWageIndexLocMsa() {
        return wageIndexLocMsa;
    }

    public void setWageIndexLocMsa(String wageIndexLocMsa) {
        this.wageIndexLocMsa = wageIndexLocMsa;
    }

    public String getStandAmtLocMsa() {
        return standAmtLocMsa;
    }

    public void setStandAmtLocMsa(String standAmtLocMsa) {
        this.standAmtLocMsa = standAmtLocMsa;
    }

    public String getSolComDepHospYr() {
        return solComDepHospYr;
    }

    public void setSolComDepHospYr(String solComDepHospYr) {
        this.solComDepHospYr = solComDepHospYr;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public String getTempReliefInd() {
        return tempReliefInd;
    }

    public void setTempReliefInd(String tempReliefInd) {
        this.tempReliefInd = tempReliefInd;
    }

    public String getFedPpsBlendInd() {
        return fedPpsBlendInd;
    }

    public void setFedPpsBlendInd(String fedPpsBlendInd) {
        this.fedPpsBlendInd = fedPpsBlendInd;
    }

    public BigDecimal getFacSpecRate() {
        return facSpecRate;
    }

    public void setFacSpecRate(BigDecimal facSpecRate) {
        this.facSpecRate = facSpecRate;
    }

    public BigDecimal getCola() {
        return cola;
    }

    public void setCola(BigDecimal cola) {
        this.cola = cola;
    }

    public BigDecimal getInternRatio() {
        return internRatio;
    }

    public void setInternRatio(BigDecimal internRatio) {
        this.internRatio = internRatio;
    }

    public Integer getBedSize() {
        return bedSize;
    }

    public void setBedSize(Integer bedSize) {
        this.bedSize = bedSize;
    }

    public BigDecimal getOperCstchgRatio() {
        return operCstchgRatio;
    }

    public void setOperCstchgRatio(BigDecimal operCstchgRatio) {
        this.operCstchgRatio = operCstchgRatio;
    }

    public BigDecimal getCmi() {
        return cmi;
    }

    public void setCmi(BigDecimal cmi) {
        this.cmi = cmi;
    }

    public BigDecimal getSsiRatio() {
        return ssiRatio;
    }

    public void setSsiRatio(BigDecimal ssiRatio) {
        this.ssiRatio = ssiRatio;
    }

    public BigDecimal getMedicaidRatio() {
        return medicaidRatio;
    }

    public void setMedicaidRatio(BigDecimal medicaidRatio) {
        this.medicaidRatio = medicaidRatio;
    }

    public Integer getPpsBlendYrInd() {
        return ppsBlendYrInd;
    }

    public void setPpsBlendYrInd(Integer ppsBlendYrInd) {
        this.ppsBlendYrInd = ppsBlendYrInd;
    }

    public BigDecimal getPrufUpdteFactor() {
        return prufUpdteFactor;
    }

    public void setPrufUpdteFactor(BigDecimal prufUpdteFactor) {
        this.prufUpdteFactor = prufUpdteFactor;
    }

    public BigDecimal getDshPercent() {
        return dshPercent;
    }

    public void setDshPercent(BigDecimal dshPercent) {
        this.dshPercent = dshPercent;
    }

    public String getFyeDate() {
        return fyeDate;
    }

    public void setFyeDate(String fyeDate) {
        this.fyeDate = fyeDate;
    }

    public String getSpecialPayInd() {
        return specialPayInd;
    }

    public void setSpecialPayInd(String specialPayInd) {
        this.specialPayInd = specialPayInd;
    }

    public String getHospQualInd() {
        return hospQualInd;
    }

    public void setHospQualInd(String hospQualInd) {
        this.hospQualInd = hospQualInd;
    }

    public String getGeoLocCbsa() {
        return geoLocCbsa;
    }

    public void setGeoLocCbsa(String geoLocCbsa) {
        this.geoLocCbsa = geoLocCbsa;
    }

    public BigDecimal getSpecialWageIndex() {
        return specialWageIndex;
    }

    public void setSpecialWageIndex(BigDecimal specialWageIndex) {
        this.specialWageIndex = specialWageIndex;
    }

    public BigDecimal getPassAmtCapital() {
        return passAmtCapital;
    }

    public void setPassAmtCapital(BigDecimal passAmtCapital) {
        this.passAmtCapital = passAmtCapital;
    }

    public BigDecimal getPassAmtDirMedEd() {
        return passAmtDirMedEd;
    }

    public void setPassAmtDirMedEd(BigDecimal passAmtDirMedEd) {
        this.passAmtDirMedEd = passAmtDirMedEd;
    }

    public BigDecimal getPassAmtOrganAcq() {
        return passAmtOrganAcq;
    }

    public void setPassAmtOrganAcq(BigDecimal passAmtOrganAcq) {
        this.passAmtOrganAcq = passAmtOrganAcq;
    }

    public BigDecimal getPassAmtPlusMisc() {
        return passAmtPlusMisc;
    }

    public void setPassAmtPlusMisc(BigDecimal passAmtPlusMisc) {
        this.passAmtPlusMisc = passAmtPlusMisc;
    }

    public String getCapiPpsPayCode() {
        return capiPpsPayCode;
    }

    public void setCapiPpsPayCode(String capiPpsPayCode) {
        this.capiPpsPayCode = capiPpsPayCode;
    }

    public BigDecimal getCapiHospSpecRate() {
        return capiHospSpecRate;
    }

    public void setCapiHospSpecRate(BigDecimal capiHospSpecRate) {
        this.capiHospSpecRate = capiHospSpecRate;
    }

    public BigDecimal getCapiOldHarmRate() {
        return capiOldHarmRate;
    }

    public void setCapiOldHarmRate(BigDecimal capiOldHarmRate) {
        this.capiOldHarmRate = capiOldHarmRate;
    }

    public BigDecimal getCapiNewHarmRatio() {
        return capiNewHarmRatio;
    }

    public void setCapiNewHarmRatio(BigDecimal capiNewHarmRatio) {
        this.capiNewHarmRatio = capiNewHarmRatio;
    }

    public BigDecimal getCapiCstchgRatio() {
        return capiCstchgRatio;
    }

    public void setCapiCstchgRatio(BigDecimal capiCstchgRatio) {
        this.capiCstchgRatio = capiCstchgRatio;
    }

    public String getCapiNewHosp() {
        return capiNewHosp;
    }

    public void setCapiNewHosp(String capiNewHosp) {
        this.capiNewHosp = capiNewHosp;
    }

    public BigDecimal getCapiIme() {
        return capiIme;
    }

    public void setCapiIme(BigDecimal capiIme) {
        this.capiIme = capiIme;
    }

    public BigDecimal getCapiExceptions() {
        return capiExceptions;
    }

    public void setCapiExceptions(BigDecimal capiExceptions) {
        this.capiExceptions = capiExceptions;
    }

    public BigDecimal getValBasedPurchScore() {
        return valBasedPurchScore;
    }

    public void setValBasedPurchScore(BigDecimal valBasedPurchScore) {
        this.valBasedPurchScore = valBasedPurchScore;
    }
}
