package com.cms.ltchpricer.service.impl;

import com.cms.ltchpricer.dto.WageIndexLookupResponse;
import com.cms.ltchpricer.model.IppsWageIndex;
import com.cms.ltchpricer.model.WageIndexRecord;
import com.cms.ltchpricer.repository.IppsWageIndexRepository;
import com.cms.ltchpricer.repository.LtchBlendWageIndexRepository;
import com.cms.ltchpricer.repository.RuralFloorRepository;
import com.cms.ltchpricer.repository.WageIndexRecordRepository;
import com.cms.ltchpricer.service.WageIndexService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Default implementation of WageIndexService.
 * TODO: Implement full wage index lookup and calculation logic.
 */
@Service
public class WageIndexServiceImpl implements WageIndexService {

    private final WageIndexRecordRepository ltchWageIndexRepo;
    private final IppsWageIndexRepository ippsWageIndexRepo;
    private final LtchBlendWageIndexRepository blendRepo;
    private final RuralFloorRepository ruralFloorRepo;

    public WageIndexServiceImpl(WageIndexRecordRepository ltchWageIndexRepo,
                                 IppsWageIndexRepository ippsWageIndexRepo,
                                 LtchBlendWageIndexRepository blendRepo,
                                 RuralFloorRepository ruralFloorRepo) {
        this.ltchWageIndexRepo = ltchWageIndexRepo;
        this.ippsWageIndexRepo = ippsWageIndexRepo;
        this.blendRepo = blendRepo;
        this.ruralFloorRepo = ruralFloorRepo;
    }

    @Override
    public WageIndexRecord findLtchWageIndex(String cbsaCode, LocalDate effectiveDate) {
        // TODO: Implement lookup with date-range matching
        return ltchWageIndexRepo.findByCbsaCodeAndEffectiveDate(cbsaCode, effectiveDate)
                .orElse(null);
    }

    @Override
    public IppsWageIndex findIppsWageIndex(String cbsaCode, LocalDate effectiveDate) {
        // TODO: Implement lookup with date-range matching
        return ippsWageIndexRepo.findByCbsaCodeAndEffectiveDate(cbsaCode, effectiveDate)
                .orElse(null);
    }

    @Override
    public BigDecimal findBlendedWageIndex(String providerId) {
        return blendRepo.findByProviderId(providerId)
                .map(blend -> blend.getWageIndex())
                .orElse(null);
    }

    @Override
    public WageIndexLookupResponse lookupWageIndex(String cbsaCode) {
        // TODO: Implement full wage index lookup aggregation
        WageIndexLookupResponse response = new WageIndexLookupResponse();
        response.setCbsaCode(cbsaCode);
        return response;
    }
}
