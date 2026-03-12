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
 * IPPS Wage Index entity.
 * Maps to WAGE-NEW-IPPS-INDEX-RECORD in LTCAL141 (lines 590-601).
 */
@Entity
@Table(name = "ipps_wage_index")
@Schema(description = "IPPS wage index values by CBSA code, used for short-stay outlier calculations")
public class IppsWageIndex {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "cbsa_code", nullable = false, length = 5)
    @Schema(description = "CBSA code (W-CBSA-IPPS) PIC X(5)", example = "33100")
    private String cbsaCode;

    @Column(name = "cbsa_size", length = 1)
    @Schema(description = "CBSA size indicator (W-CBSA-IPPS-SIZE): L=Large Urban, O=Other Urban, R=Rural", example = "L")
    private String cbsaSize;

    @Column(name = "effective_date", nullable = false)
    @Schema(description = "Effective date", example = "2013-10-01")
    private LocalDate effectiveDate;

    @Column(name = "wage_index", nullable = false, precision = 6, scale = 4)
    @Schema(description = "IPPS wage index (W-IPPS-WAGE-INDEX) PIC S9(02)V9(04)", example = "1.0234")
    private BigDecimal wageIndex;

    @Column(name = "pr_wage_index", nullable = false, precision = 6, scale = 4)
    @Schema(description = "Puerto Rico wage index (W-IPPS-PR-WAGE-INDEX) PIC S9(02)V9(04)", example = "0.4321")
    private BigDecimal prWageIndex;

    @Column(name = "state_name", length = 30)
    @Schema(description = "State name", example = "CALIFORNIA")
    private String stateName;

    public IppsWageIndex() {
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

    public String getCbsaSize() {
        return cbsaSize;
    }

    public void setCbsaSize(String cbsaSize) {
        this.cbsaSize = cbsaSize;
    }

    public LocalDate getEffectiveDate() {
        return effectiveDate;
    }

    public void setEffectiveDate(LocalDate effectiveDate) {
        this.effectiveDate = effectiveDate;
    }

    public BigDecimal getWageIndex() {
        return wageIndex;
    }

    public void setWageIndex(BigDecimal wageIndex) {
        this.wageIndex = wageIndex;
    }

    public BigDecimal getPrWageIndex() {
        return prWageIndex;
    }

    public void setPrWageIndex(BigDecimal prWageIndex) {
        this.prWageIndex = prWageIndex;
    }

    public String getStateName() {
        return stateName;
    }

    public void setStateName(String stateName) {
        this.stateName = stateName;
    }
}
