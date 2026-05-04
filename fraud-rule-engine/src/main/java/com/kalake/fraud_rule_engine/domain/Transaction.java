package com.kalake.fraud_rule_engine.domain;

import com.kalake.fraud_rule_engine.domain.enums.TransactionCategory;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * Represents a financial transaction.
 * Used both as domain object for rule evaluation and as JPA entity.
 */
@Entity
@Table(name = "transactions")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Transaction {

    @Id
    @EqualsAndHashCode.Include
    private String transactionId;   // We use String (UUID) as business key

    @Column(nullable = false)
    private String customerId;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    @Column(nullable = false)
    private String merchant;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionCategory category;

    @Column(length = 500)
    private String description;

    @Column(length = 45)
    private String ipAddress;

    // For JPA and builder compatibility
    @PrePersist
    protected void onCreate() {
        if (this.transactionId == null) {
            this.transactionId = UUID.randomUUID().toString();
        }
    }

    // Optional: Helper method used by rules
    public boolean isHighAmount(BigDecimal threshold) {
        return amount != null && amount.compareTo(threshold) > 0;
    }
}
