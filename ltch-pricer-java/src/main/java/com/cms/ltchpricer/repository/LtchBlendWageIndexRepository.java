package com.cms.ltchpricer.repository;

import com.cms.ltchpricer.model.LtchBlendWageIndex;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LtchBlendWageIndexRepository extends JpaRepository<LtchBlendWageIndex, Long> {

    Optional<LtchBlendWageIndex> findByProviderId(String providerId);
}
