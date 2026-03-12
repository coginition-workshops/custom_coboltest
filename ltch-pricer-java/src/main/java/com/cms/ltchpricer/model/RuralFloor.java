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
 * Rural Floor Factor entity.
 * Maps to RUFL-ADJ-TABLE / RUFL-TAB in RUFL200 (lines 467-476).
 */
@Entity
@Table(name = "rural_floor")
@Schema(description = "Rural floor wage index adjustment factors by CBSA")
public class RuralFloor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "cbsa_code", nullable = false, length = 5)
    @Schema(description = "CBSA code (RUFL-CBSA) PIC X(05)", example = "33100")
    private String cbsaCode;

    @Column(name = "effective_date", nullable = false)
    @Schema(description = "Effective date (RUFL-EFF-DATE) PIC X(08)", example = "2019-10-01")
    private LocalDate effectiveDate;

    @Column(name = "floor_factor", nullable = false, precision = 6, scale = 4)
    @Schema(description = "Rural floor wage index factor (RUFL-WI3) PIC 9(02)V9(04)", example = "0.8623")
    private BigDecimal floorFactor;

    public RuralFloor() {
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

    public BigDecimal getFloorFactor() {
        return floorFactor;
    }

    public void setFloorFactor(BigDecimal floorFactor) {
        this.floorFactor = floorFactor;
    }
}
