package com.cms.ltchpricer.repository;

import com.cms.ltchpricer.model.WageIndexFloorRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WageIndexFloorRuleRepository extends JpaRepository<WageIndexFloorRule, Long> {

    List<WageIndexFloorRule> findByFiscalYear(Integer fiscalYear);

    Optional<WageIndexFloorRule> findByFiscalYearAndCbsaCode(Integer fiscalYear, String cbsaCode);
}
