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
 * IPPS DRG reference entity.
 * Maps to IPDRG141-IPDRG190 COBOL copybook PPS-DRG-TABLE / DRG-TAB structure.
 */
@Entity
@Table(name = "ipps_drg")
@Schema(description = "IPPS DRG reference data from CMS annual IPPS Final Rule Table 5")
public class IppsDrg {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fiscal_year", nullable = false)
    @Schema(description = "CMS fiscal year (October 1 - September 30)", example = "2014")
    private Integer fiscalYear;

    @Column(name = "effective_date", nullable = false)
    @Schema(description = "Effective date of the DRG data", example = "2013-10-01")
    private LocalDate effectiveDate;

    @Column(name = "drg_code", nullable = false, length = 3)
    @Schema(description = "3-character DRG code (WK-DRG-DRGX)", example = "470")
    private String drgCode;

    @Column(name = "weight", nullable = false, precision = 6, scale = 4)
    @Schema(description = "DRG payment weight (DRG-WEIGHT) PIC 9(02)V9(04)", example = "2.1495")
    private BigDecimal weight;

    @Column(name = "geometric_mean_los", nullable = false, precision = 3, scale = 1)
    @Schema(description = "Geometric mean average length of stay in days (DRG-GMALOS) PIC 9(02)V9(01)", example = "3.1")
    private BigDecimal geometricMeanLos;

    @Column(name = "arithmetic_mean_los", nullable = false, precision = 3, scale = 1)
    @Schema(description = "Arithmetic mean average length of stay (DRG-ARITH-ALOS) PIC 9(02)V9(01)", example = "3.5")
    private BigDecimal arithmeticMeanLos;

    @Column(name = "low_trim", length = 1)
    @Schema(description = "Low outlier threshold flag (DRG-LOW) PIC X(01): 'Y' or blank", example = "Y")
    private String lowTrim;

    @Column(name = "post_acute_care", length = 1)
    @Schema(description = "Post-acute care eligibility flag (DRG-PAC) PIC X(01): 'Y' or blank", example = "Y")
    private String postAcuteCare;

    @Column(name = "special_pac", length = 1)
    @Schema(description = "Special post-acute care flag (DRG-SPPAC) PIC X(01): 'Y' or blank", example = " ")
    private String specialPac;

    @Column(name = "description", length = 26)
    @Schema(description = "DRG description text (DRG-DESC) PIC X(26)", example = "MAJOR JOINT REPLACEMENT")
    private String description;

    public IppsDrg() {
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

    public LocalDate getEffectiveDate() {
        return effectiveDate;
    }

    public void setEffectiveDate(LocalDate effectiveDate) {
        this.effectiveDate = effectiveDate;
    }

    public String getDrgCode() {
        return drgCode;
    }

    public void setDrgCode(String drgCode) {
        this.drgCode = drgCode;
    }

    public BigDecimal getWeight() {
        return weight;
    }

    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }

    public BigDecimal getGeometricMeanLos() {
        return geometricMeanLos;
    }

    public void setGeometricMeanLos(BigDecimal geometricMeanLos) {
        this.geometricMeanLos = geometricMeanLos;
    }

    public BigDecimal getArithmeticMeanLos() {
        return arithmeticMeanLos;
    }

    public void setArithmeticMeanLos(BigDecimal arithmeticMeanLos) {
        this.arithmeticMeanLos = arithmeticMeanLos;
    }

    public String getLowTrim() {
        return lowTrim;
    }

    public void setLowTrim(String lowTrim) {
        this.lowTrim = lowTrim;
    }

    public String getPostAcuteCare() {
        return postAcuteCare;
    }

    public void setPostAcuteCare(String postAcuteCare) {
        this.postAcuteCare = postAcuteCare;
    }

    public String getSpecialPac() {
        return specialPac;
    }

    public void setSpecialPac(String specialPac) {
        this.specialPac = specialPac;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
