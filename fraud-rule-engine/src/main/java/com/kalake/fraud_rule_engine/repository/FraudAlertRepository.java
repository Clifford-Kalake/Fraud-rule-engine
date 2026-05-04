package com.kalake.fraud_rule_engine.repository;

import com.kalake.fraud_rule_engine.domain.FraudAlert;
import com.kalake.fraud_rule_engine.domain.enums.FraudDecision;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for fraud alerts.
 */
@Repository
public interface FraudAlertRepository extends JpaRepository<FraudAlert, String> {

    /**
     * Find all non-allowed (flagged) alerts, newest first.
     */
    List<FraudAlert> findByFinalDecisionNotOrderByTimestampDesc(FraudDecision decision);

    List<FraudAlert> findByCustomerIdOrderByTimestampDesc(String customerId);

    long countByFinalDecision(FraudDecision decision);
}
