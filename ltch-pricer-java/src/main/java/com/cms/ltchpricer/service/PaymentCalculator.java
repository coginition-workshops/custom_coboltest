package com.cms.ltchpricer.service;

import com.cms.ltchpricer.dto.PricingResponse;
import com.cms.ltchpricer.model.BillRecord;
import com.cms.ltchpricer.model.ProviderRecord;

/**
 * Payment calculator interface.
 * Implementations handle different payment calculation strategies
 * (normal DRG, short-stay outlier, blend year, etc.)
 * corresponding to the various return codes in LTCAL141.
 */
public interface PaymentCalculator {

    /**
     * Calculate the payment for a bill given the provider record.
     *
     * @param bill     the bill record with claim data
     * @param provider the provider record with facility-specific data
     * @return the pricing response with calculated payment amounts
     */
    PricingResponse calculate(BillRecord bill, ProviderRecord provider);
}
