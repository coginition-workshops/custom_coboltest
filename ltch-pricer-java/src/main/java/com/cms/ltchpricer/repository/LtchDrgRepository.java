package com.cms.ltchpricer.repository;

import com.cms.ltchpricer.model.LtchDrg;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LtchDrgRepository extends JpaRepository<LtchDrg, Long> {

    List<LtchDrg> findByFiscalYear(Integer fiscalYear);

    Optional<LtchDrg> findByFiscalYearAndDrgCode(Integer fiscalYear, String drgCode);
}
