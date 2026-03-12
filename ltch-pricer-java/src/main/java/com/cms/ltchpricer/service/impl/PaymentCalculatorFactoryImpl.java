package com.cms.ltchpricer.service.impl;

import com.cms.ltchpricer.model.BillRecord;
import com.cms.ltchpricer.model.ProviderRecord;
import com.cms.ltchpricer.service.PaymentCalculator;
import com.cms.ltchpricer.service.PaymentCalculatorFactory;
import org.springframework.stereotype.Service;

/**
 * Default implementation of PaymentCalculatorFactory.
 * TODO: Implement calculator selection logic based on bill/provider characteristics.
 */
@Service
public class PaymentCalculatorFactoryImpl implements PaymentCalculatorFactory {

    @Override
    public PaymentCalculator getCalculator(BillRecord bill, ProviderRecord provider) {
        // TODO: Implement factory logic to select appropriate calculator
        // Based on:
        //   - Provider blend year indicator (P-NEW-PPS-BLEND-YR-IND)
        //   - Short-stay vs. normal stay (LOS vs. LTCH DRG average LOS)
        //   - Blend year transitions (return codes 04-19)
        //   - Short-stay payment options (return codes 20-27)
        throw new UnsupportedOperationException("Payment calculator selection not yet implemented");
    }
}
