package com.cms.ltchpricer.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Wage Index Floor Rule entity.
 * Tracks fiscal-year-specific rules for wage index floor assignments.
 */
@Entity
@Table(name = "wage_index_floor_rules")
@Schema(description = "Fiscal-year-specific wage index floor assignment rules")
public class WageIndexFloorRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fiscal_year", nullable = false)
    @Schema(description = "CMS fiscal year", example = "2014")
    private Integer fiscalYear;

    @Column(name = "cbsa_code", nullable = false, length = 5)
    @Schema(description = "CBSA code subject to floor rule", example = "33100")
    private String cbsaCode;

    @Column(name = "state_code", nullable = false, length = 2)
    @Schema(description = "State code", example = "05")
    private String stateCode;

    @Column(name = "requires_spec_pay", nullable = false)
    @Schema(description = "Whether this CBSA requires special payment handling", example = "false")
    private Boolean requiresSpecPay;

    @Column(name = "target_cbsa", length = 5)
    @Schema(description = "Target CBSA for reclassification", example = "31080")
    private String targetCbsa;

    public WageIndexFloorRule() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getFiscalYear() {
        return fiscalYear;
    }

    public void setFiscalYear(Integer fiscalYear) {
        this.fiscalYear = fiscalYear;
    }

    public String getCbsaCode() {
        return cbsaCode;
    }

    public void setCbsaCode(String cbsaCode) {
        this.cbsaCode = cbsaCode;
    }

    public String getStateCode() {
        return stateCode;
    }

    public void setStateCode(String stateCode) {
        this.stateCode = stateCode;
    }

    public Boolean getRequiresSpecPay() {
        return requiresSpecPay;
    }

    public void setRequiresSpecPay(Boolean requiresSpecPay) {
        this.requiresSpecPay = requiresSpecPay;
    }

    public String getTargetCbsa() {
        return targetCbsa;
    }

    public void setTargetCbsa(String targetCbsa) {
        this.targetCbsa = targetCbsa;
    }
}
