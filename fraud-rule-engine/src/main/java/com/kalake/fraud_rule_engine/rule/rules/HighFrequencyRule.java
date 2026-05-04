package com.kalake.fraud_rule_engine.rule.rules;

import com.kalake.fraud_rule_engine.domain.FraudContext;
import com.kalake.fraud_rule_engine.domain.enums.FraudDecision;
import com.kalake.fraud_rule_engine.rule.FraudRule;
import com.kalake.fraud_rule_engine.rule.RuleResult;
import org.springframework.stereotype.Component;

/**
 * Detects velocity/frequency attacks using enriched context.
 */
@Component
public class HighFrequencyRule implements FraudRule {

    @Override
    public RuleResult evaluate(FraudContext context) {
        if (context.getRecentTransactionCount() > 5) {
            return RuleResult.triggered(
                    getRuleCode(),
                    "High frequency: " + context.getRecentTransactionCount() + " transactions in last 10 minutes",
                    FraudDecision.REVIEW,
                    80
            );
        }
        return RuleResult.notTriggered(getRuleCode());
    }

    @Override
    public String getRuleCode() {
        return "HIGH_FREQUENCY";
    }

    @Override
    public String getRuleName() {
        return "High Frequency Rule";
    }
}
