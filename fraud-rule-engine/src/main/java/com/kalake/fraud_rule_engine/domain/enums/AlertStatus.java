package com.kalake.fraud_rule_engine.domain.enums;

/**
 * Lifecycle status of a fraud alert.
 */
public enum AlertStatus {
    NEW,
    UNDER_REVIEW,
    CONFIRMED,
    REJECTED,
    CLOSED
}
