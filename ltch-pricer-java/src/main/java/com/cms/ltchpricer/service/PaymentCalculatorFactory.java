package com.cms.ltchpricer.service;

import com.cms.ltchpricer.model.BillRecord;
import com.cms.ltchpricer.model.ProviderRecord;

/**
 * Factory for selecting the appropriate PaymentCalculator implementation
 * based on bill and provider characteristics.
 * <p>
 * The factory determines whether to use normal DRG payment, short-stay
 * outlier payment, blend year payment, etc., mirroring the logic in
 * LTCAL141 section 3000-CALC-PAYMENT through 8000-BLEND.
 */
public interface PaymentCalculatorFactory {

    /**
     * Get the appropriate payment calculator for the given bill and provider.
     *
     * @param bill     the bill record
     * @param provider the provider record
     * @return the appropriate PaymentCalculator implementation
     */
    PaymentCalculator getCalculator(BillRecord bill, ProviderRecord provider);
}
