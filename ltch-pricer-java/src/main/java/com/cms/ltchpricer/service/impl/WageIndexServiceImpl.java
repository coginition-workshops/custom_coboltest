package com.cms.ltchpricer.service.impl;

import com.cms.ltchpricer.dto.WageIndexLookupResponse;
import com.cms.ltchpricer.model.IppsWageIndex;
import com.cms.ltchpricer.model.RuralFloor;
import com.cms.ltchpricer.model.WageIndexRecord;
import com.cms.ltchpricer.repository.IppsWageIndexRepository;
import com.cms.ltchpricer.repository.LtchBlendWageIndexRepository;
import com.cms.ltchpricer.repository.RuralFloorRepository;
import com.cms.ltchpricer.repository.WageIndexRecordRepository;
import com.cms.ltchpricer.service.WageIndexService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of WageIndexService.
 * Provides lookups for LTCH, IPPS, and blended wage indexes by CBSA code.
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
        // Try exact date match first
        WageIndexRecord exact = ltchWageIndexRepo.findByCbsaCodeAndEffectiveDate(cbsaCode, effectiveDate)
                .orElse(null);
        if (exact != null) {
            return exact;
        }
        // Fall back to most recent record for this CBSA
        List<WageIndexRecord> records = ltchWageIndexRepo.findByCbsaCode(cbsaCode);
        if (records.isEmpty()) {
            return null;
        }
        // Find the record with the latest effective date that is on or before the given date
        WageIndexRecord best = null;
        for (WageIndexRecord rec : records) {
            if (effectiveDate == null || !rec.getEffectiveDate().isAfter(effectiveDate)) {
                if (best == null || rec.getEffectiveDate().isAfter(best.getEffectiveDate())) {
                    best = rec;
                }
            }
        }
        return best != null ? best : records.get(0);
    }

    @Override
    public IppsWageIndex findIppsWageIndex(String cbsaCode, LocalDate effectiveDate) {
        // Try exact date match first
        IppsWageIndex exact = ippsWageIndexRepo.findByCbsaCodeAndEffectiveDate(cbsaCode, effectiveDate)
                .orElse(null);
        if (exact != null) {
            return exact;
        }
        // Fall back to most recent record for this CBSA
        List<IppsWageIndex> records = ippsWageIndexRepo.findByCbsaCode(cbsaCode);
        if (records.isEmpty()) {
            return null;
        }
        // Find the record with the latest effective date on or before the given date
        IppsWageIndex best = null;
        for (IppsWageIndex rec : records) {
            if (effectiveDate == null || !rec.getEffectiveDate().isAfter(effectiveDate)) {
                if (best == null || rec.getEffectiveDate().isAfter(best.getEffectiveDate())) {
                    best = rec;
                }
            }
        }
        return best != null ? best : records.get(0);
    }

    @Override
    public BigDecimal findBlendedWageIndex(String providerId) {
        return blendRepo.findByProviderId(providerId)
                .map(blend -> blend.getWageIndex())
                .orElse(null);
    }

    @Override
    public WageIndexLookupResponse lookupWageIndex(String cbsaCode) {
        WageIndexLookupResponse response = new WageIndexLookupResponse();
        response.setCbsaCode(cbsaCode);

        // Populate LTCH wage index entries
        List<WageIndexRecord> ltchRecords = ltchWageIndexRepo.findByCbsaCode(cbsaCode);
        List<WageIndexLookupResponse.LtchWageIndexEntry> ltchEntries = new ArrayList<>();
        for (WageIndexRecord rec : ltchRecords) {
            WageIndexLookupResponse.LtchWageIndexEntry entry = new WageIndexLookupResponse.LtchWageIndexEntry();
            entry.setEffectiveDate(rec.getEffectiveDate());
            entry.setWageIndex1(rec.getWageIndex1());
            entry.setWageIndex2(rec.getWageIndex2());
            entry.setWageIndex3(rec.getWageIndex3());
            entry.setStateName(rec.getStateName());
            ltchEntries.add(entry);
        }
        response.setLtchWageIndexes(ltchEntries);

        // Populate IPPS wage index entries
        List<IppsWageIndex> ippsRecords = ippsWageIndexRepo.findByCbsaCode(cbsaCode);
        List<WageIndexLookupResponse.IppsWageIndexEntry> ippsEntries = new ArrayList<>();
        for (IppsWageIndex rec : ippsRecords) {
            WageIndexLookupResponse.IppsWageIndexEntry entry = new WageIndexLookupResponse.IppsWageIndexEntry();
            entry.setEffectiveDate(rec.getEffectiveDate());
            entry.setCbsaSize(rec.getCbsaSize());
            entry.setWageIndex(rec.getWageIndex());
            entry.setPrWageIndex(rec.getPrWageIndex());
            entry.setStateName(rec.getStateName());
            ippsEntries.add(entry);
        }
        response.setIppsWageIndexes(ippsEntries);

        // Populate rural floor factor (use latest effective date if multiple)
        List<RuralFloor> ruralFloors = ruralFloorRepo.findByCbsaCode(cbsaCode);
        if (!ruralFloors.isEmpty()) {
            // Pick the most recent
            RuralFloor latest = ruralFloors.get(0);
            for (RuralFloor rf : ruralFloors) {
                if (rf.getEffectiveDate().isAfter(latest.getEffectiveDate())) {
                    latest = rf;
                }
            }
            response.setRuralFloorFactor(latest.getFloorFactor());
        }

        return response;
    }
}
