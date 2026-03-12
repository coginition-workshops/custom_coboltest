package com.cms.ltchpricer.repository;

import com.cms.ltchpricer.model.RuralFloor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface RuralFloorRepository extends JpaRepository<RuralFloor, Long> {

    List<RuralFloor> findByCbsaCode(String cbsaCode);

    Optional<RuralFloor> findByCbsaCodeAndEffectiveDate(String cbsaCode, LocalDate effectiveDate);
}
