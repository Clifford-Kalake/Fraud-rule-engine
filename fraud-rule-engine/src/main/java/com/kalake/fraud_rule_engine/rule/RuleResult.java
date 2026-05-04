package com.kalake.fraud_rule_engine.rule;

import com.kalake.fraud_rule_engine.domain.enums.FraudDecision;
import lombok.Builder;
import lombok.Getter;

/**
 * Result of a single fraud rule evaluation.
 */
@Getter
@Builder
public class RuleResult {

    private final boolean triggered;
    private final String ruleCode;
    private final String reason;
    private final FraudDecision decision;
    private final int severity;

    /**
     * Static factory for when rule is triggered.
     */
    public static RuleResult triggered(String ruleCode, String reason, FraudDecision decision, int severity) {
        return RuleResult.builder()
                .triggered(true)
                .ruleCode(ruleCode)
                .reason(reason)
                .decision(decision)
                .severity(severity)
                .build();
    }

    /**
     * Static factory for when rule is NOT triggered.
     */
    public static RuleResult notTriggered(String ruleCode) {
        return RuleResult.builder()
                .triggered(false)
                .ruleCode(ruleCode)
                .decision(FraudDecision.ALLOW)
                .severity(0)
                .build();
    }
}
