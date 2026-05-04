package com.kalake.fraud_rule_engine.controller.dto;

import com.kalake.fraud_rule_engine.domain.enums.FraudDecision;
import com.kalake.fraud_rule_engine.domain.enums.Severity;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;

/**
 * Summary response for listing fraud alerts.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FraudAlertResponse {

    private String alertId;
    private String transactionId;
    private String customerId;
    private BigDecimal amount;
    private LocalDateTime timestamp;
    private FraudDecision finalDecision;
    private Severity severity;
    private Set<String> triggeredRules;
}
