package com.cms.ltchpricer.service;

import com.cms.ltchpricer.dto.WageIndexLookupResponse;
import com.cms.ltchpricer.model.IppsWageIndex;
import com.cms.ltchpricer.model.WageIndexRecord;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Service interface for wage index lookups and calculations.
 * Handles both LTCH and IPPS wage index retrieval, including
 * blended wage indexes and rural floor adjustments.
 */
public interface WageIndexService {

    /**
     * Look up the LTCH wage index for a given CBSA and effective date.
     *
     * @param cbsaCode      the CBSA code
     * @param effectiveDate the effective date
     * @return the LTCH wage index record, or null if not found
     */
    WageIndexRecord findLtchWageIndex(String cbsaCode, LocalDate effectiveDate);

    /**
     * Look up the IPPS wage index for a given CBSA and effective date.
     *
     * @param cbsaCode      the CBSA code
     * @param effectiveDate the effective date
     * @return the IPPS wage index record, or null if not found
     */
    IppsWageIndex findIppsWageIndex(String cbsaCode, LocalDate effectiveDate);

    /**
     * Get the blended wage index for a provider.
     *
     * @param providerId the 6-character provider ID
     * @return the blended wage index value, or null if not found
     */
    BigDecimal findBlendedWageIndex(String providerId);

    /**
     * Get the complete wage index lookup response for a CBSA code.
     *
     * @param cbsaCode the CBSA code
     * @return the wage index lookup response
     */
    WageIndexLookupResponse lookupWageIndex(String cbsaCode);
}
