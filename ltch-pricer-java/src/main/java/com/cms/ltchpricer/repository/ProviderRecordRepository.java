package com.cms.ltchpricer.repository;

import com.cms.ltchpricer.model.ProviderRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProviderRecordRepository extends JpaRepository<ProviderRecord, Long> {

    Optional<ProviderRecord> findByProviderNo(String providerNo);
}
