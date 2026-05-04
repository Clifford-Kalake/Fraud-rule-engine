package com.kalake.fraud_rule_engine.domain;

import com.kalake.fraud_rule_engine.domain.enums.AlertStatus;
import com.kalake.fraud_rule_engine.domain.enums.FraudDecision;
import com.kalake.fraud_rule_engine.domain.enums.Severity;
import com.kalake.fraud_rule_engine.domain.enums.TransactionCategory;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

/**
 * Represents the outcome of a fraud evaluation.
 * This is the main persistent entity for fraud alerts.
 */
@Entity
@Table(name = "fraud_alerts")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FraudAlert {

    @Id
    private String alertId;

    @Column(nullable = false)
    private String transactionId;

    @Column(nullable = false)
    private String customerId;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    @Column(nullable = false)
    private String merchant;

    @Enumerated(EnumType.STRING)
    private TransactionCategory category;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FraudDecision finalDecision;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Severity severity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AlertStatus status = AlertStatus.NEW;

    @Column(length = 1000)
    private String reason;

    @ElementCollection
    @CollectionTable(name = "alert_triggered_rules", joinColumns = @JoinColumn(name = "alert_id"))
    @Column(name = "rule_code")
    private Set<String> triggeredRules;

    private LocalDateTime evaluatedAt;

    @PrePersist
    protected void onCreate() {
        if (this.alertId == null) {
            this.alertId = UUID.randomUUID().toString();
        }
        if (this.evaluatedAt == null) {
            this.evaluatedAt = LocalDateTime.now();
        }
    }
}
