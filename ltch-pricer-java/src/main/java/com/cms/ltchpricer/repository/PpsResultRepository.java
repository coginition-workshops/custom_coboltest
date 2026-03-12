package com.cms.ltchpricer.repository;

import com.cms.ltchpricer.model.PpsResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PpsResultRepository extends JpaRepository<PpsResult, Long> {

    List<PpsResult> findByProviderNo(String providerNo);

    List<PpsResult> findByDrgCode(String drgCode);
}
