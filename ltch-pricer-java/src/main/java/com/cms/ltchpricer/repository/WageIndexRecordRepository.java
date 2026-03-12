package com.cms.ltchpricer.repository;

import com.cms.ltchpricer.model.WageIndexRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface WageIndexRecordRepository extends JpaRepository<WageIndexRecord, Long> {

    List<WageIndexRecord> findByCbsaCode(String cbsaCode);

    Optional<WageIndexRecord> findByCbsaCodeAndEffectiveDate(String cbsaCode, LocalDate effectiveDate);
}
