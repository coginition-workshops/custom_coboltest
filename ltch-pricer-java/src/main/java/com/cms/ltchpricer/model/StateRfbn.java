package com.cms.ltchpricer.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

/**
 * State-Specific RFBN (Reclassification from Budget Neutrality) entity.
 * Maps to PPS-SSRFBN-TABLE / SSRFBN-TAB in IRFBN102 (lines 147-158).
 */
@Entity
@Table(name = "state_rfbn")
@Schema(description = "State-specific reclassification from budget neutrality adjustment factors")
public class StateRfbn {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "state_code", nullable = false, length = 2)
    @Schema(description = "2-digit state code (WK-SSRFBN-STATE) PIC 99", example = "05")
    private String stateCode;

    @Column(name = "rfbn_value", nullable = false, precision = 6, scale = 5)
    @Schema(description = "RFBN adjustment value (WK-SSRFBN-RATE) PIC 9(1)V9(5)", example = "0.99415")
    private BigDecimal rfbnValue;

    @Column(name = "state_fips", nullable = false, length = 2)
    @Schema(description = "State FIPS code (WK-SSRFBN-CODE2) PIC 99", example = "05")
    private String stateFips;

    @Column(name = "state_name", nullable = false, length = 20)
    @Schema(description = "State name (WK-SSRFBN-STNAM) PIC X(20)", example = "CALIFORNIA")
    private String stateName;

    public StateRfbn() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStateCode() {
        return stateCode;
    }

    public void setStateCode(String stateCode) {
        this.stateCode = stateCode;
    }

    public BigDecimal getRfbnValue() {
        return rfbnValue;
    }

    public void setRfbnValue(BigDecimal rfbnValue) {
        this.rfbnValue = rfbnValue;
    }

    public String getStateFips() {
        return stateFips;
    }

    public void setStateFips(String stateFips) {
        this.stateFips = stateFips;
    }

    public String getStateName() {
        return stateName;
    }

    public void setStateName(String stateName) {
        this.stateName = stateName;
    }
}
