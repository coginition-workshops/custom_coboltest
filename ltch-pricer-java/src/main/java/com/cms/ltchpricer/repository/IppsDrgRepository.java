package com.cms.ltchpricer.repository;

import com.cms.ltchpricer.model.IppsDrg;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IppsDrgRepository extends JpaRepository<IppsDrg, Long> {

    List<IppsDrg> findByFiscalYear(Integer fiscalYear);

    Optional<IppsDrg> findByFiscalYearAndDrgCode(Integer fiscalYear, String drgCode);
}
