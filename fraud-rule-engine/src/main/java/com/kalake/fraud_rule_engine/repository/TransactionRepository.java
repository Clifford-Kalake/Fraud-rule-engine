package com.kalake.fraud_rule_engine.repository;

import com.kalake.fraud_rule_engine.domain.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

/**
 * Repository for Transaction entity.
 * Used primarily for data enrichment in FraudEvaluationService
 * to keep fraud rules pure and testable.
 */
@Repository
public interface TransactionRepository extends JpaRepository<Transaction, String> {

    /**
     * Count recent transactions for a customer within a time window.
     * Used by HighFrequencyRule.
     */
    @Query("""
            SELECT COUNT(t) FROM Transaction t
            WHERE t.customerId = :customerId
              AND t.timestamp >= :since
            """)
    long countRecentTransactions(@Param("customerId") String customerId,
                                 @Param("since") LocalDateTime since);

    /**
     * Check if a near-duplicate transaction exists.
     * Used by DuplicateTransactionRule.
     */
    @Query("""
            SELECT COUNT(t) > 0 FROM Transaction t
            WHERE t.customerId = :customerId
              AND t.amount = :amount
              AND t.merchant = :merchant
              AND t.timestamp BETWEEN :startTime AND :endTime
            """)
    boolean existsDuplicateTransaction(@Param("customerId") String customerId,
                                       @Param("amount") BigDecimal amount,
                                       @Param("merchant") String merchant,
                                       @Param("startTime") LocalDateTime startTime,
                                       @Param("endTime") LocalDateTime endTime);

    /**
     * Convenience method used by FraudEvaluationService.
     */
    default boolean existsDuplicateTransaction(String customerId,
                                               BigDecimal amount,
                                               String merchant,
                                               LocalDateTime referenceTime) {
        LocalDateTime startTime = referenceTime.minusSeconds(30);
        LocalDateTime endTime = referenceTime.plusSeconds(30);
        return existsDuplicateTransaction(customerId, amount, merchant, startTime, endTime);
    }

    /**
     * Find the most recent transaction for a customer.
     */
    Optional<Transaction> findFirstByCustomerIdOrderByTimestampDesc(String customerId);

    /**
     * Count transactions by customer in a specific day (for daily spending rules).
     */
    @Query("""
            SELECT COUNT(t) FROM Transaction t
            WHERE t.customerId = :customerId
              AND DATE(t.timestamp) = DATE(:date)
            """)
    long countTransactionsByCustomerAndDate(@Param("customerId") String customerId,
                                            @Param("date") LocalDateTime date);

    /**
     * Sum of amounts for a customer in the last N hours.
     */
    @Query("""
            SELECT COALESCE(SUM(t.amount), 0) FROM Transaction t
            WHERE t.customerId = :customerId
              AND t.timestamp >= :since
            """)
    BigDecimal sumAmountByCustomerSince(@Param("customerId") String customerId,
                                        @Param("since") LocalDateTime since);
}
