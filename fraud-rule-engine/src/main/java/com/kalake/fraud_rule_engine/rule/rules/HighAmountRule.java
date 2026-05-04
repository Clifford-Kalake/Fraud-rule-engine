package com.kalake.fraud_rule_engine.rule.rules;

import com.kalake.fraud_rule_engine.domain.FraudContext;
import com.kalake.fraud_rule_engine.domain.enums.FraudDecision;
import com.kalake.fraud_rule_engine.rule.FraudRule;
import com.kalake.fraud_rule_engine.rule.RuleResult;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Flags transactions above a high amount threshold.
 */
@Component
public class HighAmountRule implements FraudRule {

    private static final BigDecimal THRESHOLD = new BigDecimal("10000.00");

    @Override
    public RuleResult evaluate(FraudContext context) {
        if (context.getTransaction().getAmount().compareTo(THRESHOLD) > 0) {
            return RuleResult.triggered(
                    getRuleCode(),
                    "Transaction amount exceeds R10,000 threshold",
                    FraudDecision.REVIEW,
                    70
            );
        }
        return RuleResult.notTriggered(getRuleCode());
    }

    @Override
    public String getRuleCode() {
        return "HIGH_AMOUNT";
    }

    @Override
    public String getRuleName() {
        return "High Amount Rule";
    }

    @Override
    public int getSeverity() {
        return 70;
    }
}
