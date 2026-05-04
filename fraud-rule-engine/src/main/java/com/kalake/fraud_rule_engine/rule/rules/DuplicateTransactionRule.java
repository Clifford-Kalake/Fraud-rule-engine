package com.kalake.fraud_rule_engine.rule.rules;

import com.kalake.fraud_rule_engine.domain.FraudContext;
import com.kalake.fraud_rule_engine.domain.enums.FraudDecision;
import com.kalake.fraud_rule_engine.rule.FraudRule;
import com.kalake.fraud_rule_engine.rule.RuleResult;
import org.springframework.stereotype.Component;

/**
 * Detects duplicate transactions within short time window.
 */
@Component
public class DuplicateTransactionRule implements FraudRule {

    @Override
    public RuleResult evaluate(FraudContext context) {
        if (context.isDuplicateTransaction()) {
            return RuleResult.triggered(
                    getRuleCode(),
                    "Duplicate transaction detected (same amount + merchant within 30 seconds)",
                    FraudDecision.BLOCK,
                    90
            );
        }
        return RuleResult.notTriggered(getRuleCode());
    }

    @Override
    public String getRuleCode() {
        return "DUPLICATE_TXN";
    }

    @Override
    public String getRuleName() {
        return "Duplicate Transaction Rule";
    }
}
