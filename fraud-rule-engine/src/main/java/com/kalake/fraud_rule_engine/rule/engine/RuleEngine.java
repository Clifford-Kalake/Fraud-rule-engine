package com.kalake.fraud_rule_engine.rule.engine;

import com.kalake.fraud_rule_engine.domain.FraudContext;
import com.kalake.fraud_rule_engine.domain.FraudEvaluationResult;

/**
 * Orchestrates execution of all registered fraud rules.
 */
public interface RuleEngine {

    /**
     * Evaluates a transaction against all active rules using enriched context.
     *
     * @param context fully enriched fraud context
     * @return consolidated evaluation result
     */
    FraudEvaluationResult evaluate(FraudContext context);
}
