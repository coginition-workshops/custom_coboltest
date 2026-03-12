package com.cms.ltchpricer.service.impl;

import com.cms.ltchpricer.repository.RuralFloorRepository;
import com.cms.ltchpricer.repository.StateRfbnRepository;
import com.cms.ltchpricer.repository.WageIndexFloorRuleRepository;
import com.cms.ltchpricer.service.FloorAssignmentService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Default implementation of FloorAssignmentService.
 * TODO: Implement floor assignment logic mirroring LTCAL141 section 1900-APPLY-SSRFBN.
 */
@Service
public class FloorAssignmentServiceImpl implements FloorAssignmentService {

    private final RuralFloorRepository ruralFloorRepo;
    private final StateRfbnRepository stateRfbnRepo;
    private final WageIndexFloorRuleRepository floorRuleRepo;

    public FloorAssignmentServiceImpl(RuralFloorRepository ruralFloorRepo,
                                       StateRfbnRepository stateRfbnRepo,
                                       WageIndexFloorRuleRepository floorRuleRepo) {
        this.ruralFloorRepo = ruralFloorRepo;
        this.stateRfbnRepo = stateRfbnRepo;
        this.floorRuleRepo = floorRuleRepo;
    }

    @Override
    public BigDecimal getRuralFloorFactor(String cbsaCode, LocalDate effectiveDate) {
        // TODO: Implement rural floor lookup
        return ruralFloorRepo.findByCbsaCodeAndEffectiveDate(cbsaCode, effectiveDate)
                .map(rf -> rf.getFloorFactor())
                .orElse(null);
    }

    @Override
    public BigDecimal getStateRfbnAdjustment(String stateCode) {
        // TODO: Implement state RFBN lookup
        return stateRfbnRepo.findByStateCode(stateCode)
                .map(rfbn -> rfbn.getRfbnValue())
                .orElse(null);
    }

    @Override
    public BigDecimal applyWageIndexFloor(BigDecimal wageIndex, String cbsaCode,
                                           String stateCode, Integer fiscalYear,
                                           LocalDate effectiveDate) {
        // TODO: Implement full floor assignment logic
        // 1. Check wage index floor rules for the fiscal year and CBSA
        // 2. Apply rural floor if applicable
        // 3. Apply state-specific RFBN adjustment
        return wageIndex;
    }
}
