package com.kalake.fraud_rule_engine.domain.enums;

/**
 * Final decision after running all fraud rules.
 */
public enum FraudDecision {
    ALLOW,
    REVIEW,
    BLOCK
}
