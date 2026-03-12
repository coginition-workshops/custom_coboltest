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
 * LTCH Wage Index entity.
 * Maps to WAGE-NEW-INDEX-RECORD in LTCAL141 (lines 578-583).
 */
@Entity
@Table(name = "ltch_wage_index")
@Schema(description = "LTCH wage index values by CBSA code and effective date")
public class WageIndexRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "cbsa_code", nullable = false, length = 5)
    @Schema(description = "Core Based Statistical Area code (W-CBSA) PIC X(5)", example = "33100")
    private String cbsaCode;

    @Column(name = "effective_date", nullable = false)
    @Schema(description = "Effective date for this wage index", example = "2013-10-01")
    private LocalDate effectiveDate;

    @Column(name = "wage_index1", nullable = false, precision = 6, scale = 4)
    @Schema(description = "Primary wage index (W-WAGE-INDEX1) PIC S9(02)V9(04)", example = "1.0234")
    private BigDecimal wageIndex1;

    @Column(name = "wage_index2", nullable = false, precision = 6, scale = 4)
    @Schema(description = "Secondary wage index (W-WAGE-INDEX2) PIC S9(02)V9(04)", example = "1.0234")
    private BigDecimal wageIndex2;

    @Column(name = "wage_index3", nullable = false, precision = 6, scale = 4)
    @Schema(description = "Tertiary wage index (W-WAGE-INDEX3) PIC S9(02)V9(04)", example = "0.0000")
    private BigDecimal wageIndex3;

    @Column(name = "state_name", length = 30)
    @Schema(description = "State name associated with this CBSA", example = "CALIFORNIA")
    private String stateName;

    public WageIndexRecord() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCbsaCode() {
        return cbsaCode;
    }

    public void setCbsaCode(String cbsaCode) {
        this.cbsaCode = cbsaCode;
    }

    public LocalDate getEffectiveDate() {
        return effectiveDate;
    }

    public void setEffectiveDate(LocalDate effectiveDate) {
        this.effectiveDate = effectiveDate;
    }

    public BigDecimal getWageIndex1() {
        return wageIndex1;
    }

    public void setWageIndex1(BigDecimal wageIndex1) {
        this.wageIndex1 = wageIndex1;
    }

    public BigDecimal getWageIndex2() {
        return wageIndex2;
    }

    public void setWageIndex2(BigDecimal wageIndex2) {
        this.wageIndex2 = wageIndex2;
    }

    public BigDecimal getWageIndex3() {
        return wageIndex3;
    }

    public void setWageIndex3(BigDecimal wageIndex3) {
        this.wageIndex3 = wageIndex3;
    }

    public String getStateName() {
        return stateName;
    }

    public void setStateName(String stateName) {
        this.stateName = stateName;
    }
}
