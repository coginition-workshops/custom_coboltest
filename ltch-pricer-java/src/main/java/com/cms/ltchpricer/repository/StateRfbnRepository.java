package com.cms.ltchpricer.repository;

import com.cms.ltchpricer.model.StateRfbn;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StateRfbnRepository extends JpaRepository<StateRfbn, Long> {

    Optional<StateRfbn> findByStateCode(String stateCode);
}
