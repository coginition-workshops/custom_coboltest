package com.cms.ltchpricer.service;

import com.cms.ltchpricer.dto.PricingRequest;
import com.cms.ltchpricer.dto.PricingResponse;

/**
 * Core pricer service interface.
 * Orchestrates the LTCH PPS pricing calculation by coordinating
 * wage index lookup, floor assignment, and payment calculation.
 */
public interface PricerService {

    /**
     * Calculate LTCH PPS payment for a given bill.
     *
     * @param request the pricing request containing bill input fields
     * @return the pricing response with all PPS output fields
     */
    PricingResponse calculatePrice(PricingRequest request);
}
