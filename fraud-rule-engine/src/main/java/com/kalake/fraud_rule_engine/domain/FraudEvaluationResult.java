package com.kalake.fraud_rule_engine.domain;

import com.kalake.fraud_rule_engine.domain.enums.FraudDecision;
import com.kalake.fraud_rule_engine.domain.enums.Severity;
import com.kalake.fraud_rule_engine.rule.RuleResult;
import lombok.Builder;
import lombok.Getter;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Immutable result returned by the RuleEngine after evaluating all rules.
 */
@Getter
@Builder
public class FraudEvaluationResult {

    private final FraudDecision finalDecision;
    private final Severity severity;
    private final String summaryReason;
    private final List<RuleResult> triggeredRules;

    /**
     * Factory method to create result from triggered rules.
     */
    public static FraudEvaluationResult from(List<RuleResult> triggeredRules, Transaction transaction) {
        if (triggeredRules.isEmpty()) {
            return FraudEvaluationResult.builder()
                    .finalDecision(FraudDecision.ALLOW)
                    .severity(Severity.LOW)
                    .summaryReason("No rules triggered")
                    .triggeredRules(List.of())
                    .build();
        }

        // Determine final decision and severity based on triggered rules
        boolean shouldBlock = triggeredRules.stream()
                .anyMatch(r -> r.getDecision() == FraudDecision.BLOCK);

        FraudDecision decision = shouldBlock ? FraudDecision.BLOCK : FraudDecision.REVIEW;
        Severity severity = calculateSeverity(triggeredRules);

        String summary = triggeredRules.stream()
                .map(RuleResult::getReason)
                .collect(Collectors.joining("; "));

        return FraudEvaluationResult.builder()
                .finalDecision(decision)
                .severity(severity)
                .summaryReason(summary)
                .triggeredRules(triggeredRules)
                .build();
    }

    private static Severity calculateSeverity(List<RuleResult> rules) {
        if (rules.stream().anyMatch(r -> r.getSeverity() >= 90)) return Severity.CRITICAL;
        if (rules.stream().anyMatch(r -> r.getSeverity() >= 70)) return Severity.HIGH;
        if (rules.stream().anyMatch(r -> r.getSeverity() >= 40)) return Severity.MEDIUM;
        return Severity.LOW;
    }

    /**
     * Returns set of rule codes that were triggered (useful for persistence).
     */
    public Set<String> getTriggeredRuleCodes() {
        return triggeredRules.stream()
                .map(RuleResult::getRuleCode)
                .collect(Collectors.toSet());
    }
}
