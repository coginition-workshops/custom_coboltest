package com.cms.ltchpricer.repository;

import com.cms.ltchpricer.model.IppsWageIndex;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface IppsWageIndexRepository extends JpaRepository<IppsWageIndex, Long> {

    List<IppsWageIndex> findByCbsaCode(String cbsaCode);

    Optional<IppsWageIndex> findByCbsaCodeAndEffectiveDate(String cbsaCode, LocalDate effectiveDate);
}
