package com.kalake.fraud_rule_engine.rule;

import com.kalake.fraud_rule_engine.domain.FraudContext;

/**
 * Core interface for all fraud detection rules.
 * Rules are pure, stateless, and receive enriched context.
 */
public interface FraudRule {

    /**
     * Evaluates the transaction using enriched context.
     *
     * @param context enriched fraud evaluation context
     * @return RuleResult indicating whether this rule was triggered
     */
    RuleResult evaluate(FraudContext context);

    /**
     * Unique business code for this rule (used in logging, audit, and persistence).
     */
    String getRuleCode();

    /**
     * Human-readable name of the rule.
     */
    String getRuleName();

    /**
     * Default severity when this rule triggers.
     */
    default int getSeverity() {
        return 50;
    }

    /**
     * Whether this rule is currently active.
     * Can be controlled via configuration in the future.
     */
    default boolean isEnabled() {
        return true;
    }
}
