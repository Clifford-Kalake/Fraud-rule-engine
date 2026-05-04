package com.kalake.fraud_rule_engine.rule.engine;

import com.kalake.fraud_rule_engine.domain.FraudContext;
import com.kalake.fraud_rule_engine.domain.FraudEvaluationResult;
import com.kalake.fraud_rule_engine.rule.FraudRule;
import com.kalake.fraud_rule_engine.rule.RuleResult;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Default implementation of the Rule Engine.
 * Executes all registered fraud rules against enriched context.
 */
@Component
@RequiredArgsConstructor
public class DefaultRuleEngine implements RuleEngine {

    private static final Logger log = LoggerFactory.getLogger(DefaultRuleEngine.class);

    private final List<FraudRule> rules;

    @Override
    public FraudEvaluationResult evaluate(FraudContext context) {
        String txId = context.getTransaction().getTransactionId();
        log.info("Starting fraud evaluation for transaction: {}", txId);

        List<RuleResult> triggeredRules = new ArrayList<>();

        for (FraudRule rule : rules) {
            if (!rule.isEnabled()) {
                continue;
            }

            RuleResult result = rule.evaluate(context);
            if (result.isTriggered()) {
                log.warn("Rule '{}' triggered for transaction {}. Reason: {}",
                        rule.getRuleCode(), txId, result.getReason());
                triggeredRules.add(result);
            }
        }

        FraudEvaluationResult finalResult = FraudEvaluationResult.from(triggeredRules, context.getTransaction());

        log.info("Evaluation completed for transaction {}. Decision: {} | Rules triggered: {}",
                txId, finalResult.getFinalDecision(), triggeredRules.size());

        return finalResult;
    }
}
