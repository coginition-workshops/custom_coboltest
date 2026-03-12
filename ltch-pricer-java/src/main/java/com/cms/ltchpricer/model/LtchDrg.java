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
 * LTCH DRG reference entity.
 * Maps to W-DRG-TABLE / WWM-ENTRY in LTDRG141 (lines 496-503).
 */
@Entity
@Table(name = "ltch_drg")
@Schema(description = "LTCH DRG weights, average LOS, and IPPS comparable thresholds")
public class LtchDrg {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fiscal_year", nullable = false)
    @Schema(description = "CMS fiscal year", example = "2014")
    private Integer fiscalYear;

    @Column(name = "drg_code", nullable = false, length = 3)
    @Schema(description = "3-character MS-LTC-DRG code (WWM-DRG) PIC X(3)", example = "189")
    private String drgCode;

    @Column(name = "relative_weight", nullable = false, precision = 5, scale = 4)
    @Schema(description = "Relative weight (WWM-RELWT) PIC 9(1)V9(4)", example = "0.9161")
    private BigDecimal relativeWeight;

    @Column(name = "average_los", nullable = false, precision = 3, scale = 1)
    @Schema(description = "Average length of stay in days (WWM-ALOS) PIC 9(2)V9(1)", example = "21.6")
    private BigDecimal averageLos;

    @Column(name = "ipps_threshold", nullable = false, precision = 4, scale = 1)
    @Schema(description = "IPPS comparable threshold days (WWM-IPTHRESH) PIC 9(3)V9(1)", example = "8.0")
    private BigDecimal ippsThreshold;

    public LtchDrg() {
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

    public String getDrgCode() {
        return drgCode;
    }

    public void setDrgCode(String drgCode) {
        this.drgCode = drgCode;
    }

    public BigDecimal getRelativeWeight() {
        return relativeWeight;
    }

    public void setRelativeWeight(BigDecimal relativeWeight) {
        this.relativeWeight = relativeWeight;
    }

    public BigDecimal getAverageLos() {
        return averageLos;
    }

    public void setAverageLos(BigDecimal averageLos) {
        this.averageLos = averageLos;
    }

    public BigDecimal getIppsThreshold() {
        return ippsThreshold;
    }

    public void setIppsThreshold(BigDecimal ippsThreshold) {
        this.ippsThreshold = ippsThreshold;
    }
}
