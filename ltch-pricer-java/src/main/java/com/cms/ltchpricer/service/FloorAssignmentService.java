package com.cms.ltchpricer.service;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Service interface for wage index floor assignment logic.
 * Implements the rural floor and state-specific RFBN adjustments
 * as defined in the COBOL pricer.
 */
public interface FloorAssignmentService {

    /**
     * Get the rural floor factor for a CBSA on a given date.
     *
     * @param cbsaCode      the CBSA code
     * @param effectiveDate the effective date
     * @return the rural floor factor, or null if no floor applies
     */
    BigDecimal getRuralFloorFactor(String cbsaCode, LocalDate effectiveDate);

    /**
     * Get the state-specific RFBN adjustment value.
     *
     * @param stateCode the 2-digit state code
     * @return the RFBN adjustment value, or null if not found
     */
    BigDecimal getStateRfbnAdjustment(String stateCode);

    /**
     * Apply the wage index floor to the given wage index value.
     *
     * @param wageIndex     the original wage index
     * @param cbsaCode      the CBSA code
     * @param stateCode     the state code
     * @param fiscalYear    the fiscal year
     * @param effectiveDate the effective date
     * @return the adjusted wage index (may be unchanged if no floor applies)
     */
    BigDecimal applyWageIndexFloor(BigDecimal wageIndex, String cbsaCode,
                                    String stateCode, Integer fiscalYear,
                                    LocalDate effectiveDate);
}
