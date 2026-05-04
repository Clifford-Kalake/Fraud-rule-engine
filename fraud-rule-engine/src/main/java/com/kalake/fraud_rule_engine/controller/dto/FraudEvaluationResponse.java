package com.kalake.fraud_rule_engine.controller.dto;

import com.kalake.fraud_rule_engine.domain.enums.FraudDecision;
import com.kalake.fraud_rule_engine.domain.enums.Severity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;

/**
 * Response after fraud evaluation.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FraudEvaluationResponse {

    private String alertId;
    private String transactionId;
    private String customerId;

    private BigDecimal amount;
    private LocalDateTime timestamp;
    private String merchant;

    private FraudDecision finalDecision;
    private Severity severity;
    private String reason;

    private Set<String> triggeredRules;

    @Schema(example = "2026-04-30T19:15:45.123456")
    private LocalDateTime evaluatedAt;
}
