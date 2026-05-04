package com.kalake.fraud_rule_engine.exception;

/**
 * Domain-specific exception for fraud rule engine failures.
 */
public class FraudRuleException extends RuntimeException {

    public FraudRuleException(String message) {
        super(message);
    }

    public FraudRuleException(String message, Throwable cause) {
        super(message, cause);
    }
}
