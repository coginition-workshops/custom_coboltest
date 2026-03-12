package com.cms.ltchpricer.service.impl;

import com.cms.ltchpricer.model.RuralFloor;
import com.cms.ltchpricer.model.WageIndexFloorRule;
import com.cms.ltchpricer.repository.RuralFloorRepository;
import com.cms.ltchpricer.repository.StateRfbnRepository;
import com.cms.ltchpricer.repository.WageIndexFloorRuleRepository;
import com.cms.ltchpricer.service.FloorAssignmentService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;

/**
 * Implementation of FloorAssignmentService.
 * Applies rural floor and state-specific RFBN adjustments to the wage index.
 * Mirrors LTCAL141 section 1900-APPLY-SSRFBN.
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
        // Try exact date match first
        BigDecimal exact = ruralFloorRepo.findByCbsaCodeAndEffectiveDate(cbsaCode, effectiveDate)
                .map(rf -> rf.getFloorFactor())
                .orElse(null);
        if (exact != null) {
            return exact;
        }
        // Fall back to the most recent floor for this CBSA on or before the date
        List<RuralFloor> floors = ruralFloorRepo.findByCbsaCode(cbsaCode);
        if (floors.isEmpty()) {
            return null;
        }
        RuralFloor best = null;
        for (RuralFloor rf : floors) {
            if (effectiveDate == null || !rf.getEffectiveDate().isAfter(effectiveDate)) {
                if (best == null || rf.getEffectiveDate().isAfter(best.getEffectiveDate())) {
                    best = rf;
                }
            }
        }
        return best != null ? best.getFloorFactor() : null;
    }

    @Override
    public BigDecimal getStateRfbnAdjustment(String stateCode) {
        return stateRfbnRepo.findByStateCode(stateCode)
                .map(rfbn -> rfbn.getRfbnValue())
                .orElse(null);
    }

    @Override
    public BigDecimal applyWageIndexFloor(BigDecimal wageIndex, String cbsaCode,
                                           String stateCode, Integer fiscalYear,
                                           LocalDate effectiveDate) {
        if (wageIndex == null) {
            return wageIndex;
        }

        BigDecimal adjustedIndex = wageIndex;

        // 1. Check for fiscal-year-specific floor rule for this CBSA
        if (fiscalYear != null && cbsaCode != null) {
            WageIndexFloorRule floorRule = floorRuleRepo
                    .findByFiscalYearAndCbsaCode(fiscalYear, cbsaCode)
                    .orElse(null);

            if (floorRule != null && floorRule.getTargetCbsa() != null) {
                // If a target CBSA is specified, use its rural floor factor
                BigDecimal targetFloor = getRuralFloorFactor(floorRule.getTargetCbsa(), effectiveDate);
                if (targetFloor != null && targetFloor.compareTo(adjustedIndex) > 0) {
                    adjustedIndex = targetFloor;
                }
            }
        }

        // 2. Apply rural floor if applicable (wage index cannot be below rural floor)
        if (cbsaCode != null) {
            BigDecimal ruralFloor = getRuralFloorFactor(cbsaCode, effectiveDate);
            if (ruralFloor != null && ruralFloor.compareTo(adjustedIndex) > 0) {
                adjustedIndex = ruralFloor;
            }
        }

        // 3. Apply state-specific RFBN adjustment (multiplicative)
        if (stateCode != null) {
            BigDecimal rfbnAdj = getStateRfbnAdjustment(stateCode);
            if (rfbnAdj != null && rfbnAdj.compareTo(BigDecimal.ZERO) > 0) {
                adjustedIndex = adjustedIndex.multiply(rfbnAdj)
                        .setScale(4, RoundingMode.HALF_UP);
            }
        }

        return adjustedIndex;
    }
}
