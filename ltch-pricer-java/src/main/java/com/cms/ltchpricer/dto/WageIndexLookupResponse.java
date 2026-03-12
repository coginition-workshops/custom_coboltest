package com.cms.ltchpricer.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Wage index lookup response DTO.
 */
@Schema(description = "Wage index lookup response for a given CBSA code, including LTCH and IPPS wage index history")
public class WageIndexLookupResponse {

    @Schema(description = "CBSA code", example = "33100")
    private String cbsaCode;

    @Schema(description = "LTCH wage index entries for this CBSA")
    private List<LtchWageIndexEntry> ltchWageIndexes;

    @Schema(description = "IPPS wage index entries for this CBSA")
    private List<IppsWageIndexEntry> ippsWageIndexes;

    @Schema(description = "Blended wage index (if provider-specific blend exists)")
    private BigDecimal blendedWageIndex;

    @Schema(description = "Rural floor factor (if applicable)")
    private BigDecimal ruralFloorFactor;

    public WageIndexLookupResponse() {
    }

    public String getCbsaCode() {
        return cbsaCode;
    }

    public void setCbsaCode(String cbsaCode) {
        this.cbsaCode = cbsaCode;
    }

    public List<LtchWageIndexEntry> getLtchWageIndexes() {
        return ltchWageIndexes;
    }

    public void setLtchWageIndexes(List<LtchWageIndexEntry> ltchWageIndexes) {
        this.ltchWageIndexes = ltchWageIndexes;
    }

    public List<IppsWageIndexEntry> getIppsWageIndexes() {
        return ippsWageIndexes;
    }

    public void setIppsWageIndexes(List<IppsWageIndexEntry> ippsWageIndexes) {
        this.ippsWageIndexes = ippsWageIndexes;
    }

    public BigDecimal getBlendedWageIndex() {
        return blendedWageIndex;
    }

    public void setBlendedWageIndex(BigDecimal blendedWageIndex) {
        this.blendedWageIndex = blendedWageIndex;
    }

    public BigDecimal getRuralFloorFactor() {
        return ruralFloorFactor;
    }

    public void setRuralFloorFactor(BigDecimal ruralFloorFactor) {
        this.ruralFloorFactor = ruralFloorFactor;
    }

    /**
     * LTCH wage index entry for a specific effective date.
     */
    @Schema(description = "Single LTCH wage index record")
    public static class LtchWageIndexEntry {

        @Schema(description = "Effective date", example = "2013-10-01")
        private LocalDate effectiveDate;

        @Schema(description = "Primary wage index PIC S9(02)V9(04)", example = "1.0234")
        private BigDecimal wageIndex1;

        @Schema(description = "Secondary wage index PIC S9(02)V9(04)", example = "1.0234")
        private BigDecimal wageIndex2;

        @Schema(description = "Tertiary wage index PIC S9(02)V9(04)", example = "0.0000")
        private BigDecimal wageIndex3;

        @Schema(description = "State name", example = "CALIFORNIA")
        private String stateName;

        public LtchWageIndexEntry() {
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

    /**
     * IPPS wage index entry for a specific effective date.
     */
    @Schema(description = "Single IPPS wage index record")
    public static class IppsWageIndexEntry {

        @Schema(description = "Effective date", example = "2013-10-01")
        private LocalDate effectiveDate;

        @Schema(description = "CBSA size: L=Large Urban, O=Other Urban, R=Rural", example = "L")
        private String cbsaSize;

        @Schema(description = "IPPS wage index PIC S9(02)V9(04)", example = "1.0234")
        private BigDecimal wageIndex;

        @Schema(description = "Puerto Rico wage index PIC S9(02)V9(04)", example = "0.4321")
        private BigDecimal prWageIndex;

        @Schema(description = "State name", example = "CALIFORNIA")
        private String stateName;

        public IppsWageIndexEntry() {
        }

        public LocalDate getEffectiveDate() {
            return effectiveDate;
        }

        public void setEffectiveDate(LocalDate effectiveDate) {
            this.effectiveDate = effectiveDate;
        }

        public String getCbsaSize() {
            return cbsaSize;
        }

        public void setCbsaSize(String cbsaSize) {
            this.cbsaSize = cbsaSize;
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
}
