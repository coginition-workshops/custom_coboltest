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
 * LTCH Blend Wage Index entity.
 * Maps to W-IPPS-BLEND-WI-TBL / IBW-ENTRY in BLEND152 (lines 51-56).
 */
@Entity
@Table(name = "ltch_blend_wage_index")
@Schema(description = "Blended IPPS comparable wage index for LTCH providers")
public class LtchBlendWageIndex {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "provider_id", nullable = false, length = 6)
    @Schema(description = "6-character LTCH provider ID (IBW-PROV) PIC X(6)", example = "012012")
    private String providerId;

    @Column(name = "wage_index", nullable = false, precision = 6, scale = 4)
    @Schema(description = "Blended IPPS comparable wage index (IBW-WAGE-INDEX) PIC S9(02)V9(04)", example = "0.8574")
    private BigDecimal wageIndex;

    public LtchBlendWageIndex() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProviderId() {
        return providerId;
    }

    public void setProviderId(String providerId) {
        this.providerId = providerId;
    }

    public BigDecimal getWageIndex() {
        return wageIndex;
    }

    public void setWageIndex(BigDecimal wageIndex) {
        this.wageIndex = wageIndex;
    }
}
