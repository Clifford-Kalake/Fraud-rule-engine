package com.kalake.fraud_rule_engine.domain;

import com.kalake.fraud_rule_engine.domain.enums.TransactionCategory;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
/**
 * Enriched context passed to all fraud rules.
 * This keeps rules pure (no repository or DB access inside rules).
 */
@Getter
@Builder
public class FraudContext {

    // Core transaction data
    private final Transaction transaction;

    // Enriched data (prepared in FraudEvaluationService)
    private final long recentTransactionCount;     // e.g., last 10 minutes
    private final boolean isDuplicateTransaction;
    private final List<String> recentMerchants;    // for velocity/blacklist rules
    private final BigDecimal dailySpendingTotal;   // for amount rules

    // Optional customer profile data
    private final TransactionCategory mostCommonCategory;
    private final BigDecimal averageTransactionAmount;
}
