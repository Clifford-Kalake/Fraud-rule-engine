package com.kalake.fraud_rule_engine.service;

import com.kalake.fraud_rule_engine.controller.dto.FraudAlertResponse;
import com.kalake.fraud_rule_engine.controller.dto.FraudEvaluationResponse;
import com.kalake.fraud_rule_engine.controller.dto.TransactionRequest;
import com.kalake.fraud_rule_engine.domain.FraudAlert;
import com.kalake.fraud_rule_engine.domain.FraudContext;
import com.kalake.fraud_rule_engine.domain.Transaction;
import com.kalake.fraud_rule_engine.mapper.FraudMapper;
import com.kalake.fraud_rule_engine.repository.TransactionRepository;
import com.kalake.fraud_rule_engine.rule.engine.RuleEngine;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Main orchestration service for fraud evaluation.
 * Responsible for mapping, enrichment, rule execution and alert creation.
 */
@Service
@Transactional
@RequiredArgsConstructor
public class FraudEvaluationService {

    private static final Logger log = LoggerFactory.getLogger(FraudEvaluationService.class);

    private final RuleEngine ruleEngine;
    private final FraudAlertService fraudAlertService;
    private final FraudMapper fraudMapper;
    private final TransactionRepository transactionRepository;   // For enrichment only

    /**
     * Evaluates transaction for fraud.
     */
    public FraudEvaluationResponse evaluateTransaction(TransactionRequest request) {
        log.info("Received fraud evaluation request for customer: {}", request.getCustomerId());

        // 1. Map DTO → Domain
        Transaction transaction = fraudMapper.toTransaction(request);

        // Optional: Persist raw transaction (recommended for real systems)
        transaction = transactionRepository.save(transaction);

        // 2. Enrich context (repository calls happen here - rules stay pure)
        FraudContext context = enrichContext(transaction);

        // 3. Execute rules
        var evaluationResult = ruleEngine.evaluate(context);

        // 4. Build and persist alert
        FraudAlert alert = FraudAlert.builder()
                .transactionId(transaction.getTransactionId())
                .customerId(transaction.getCustomerId())
                .amount(transaction.getAmount())
                .timestamp(transaction.getTimestamp())
                .merchant(transaction.getMerchant())
                .category(transaction.getCategory())
                .finalDecision(evaluationResult.getFinalDecision())
                .severity(evaluationResult.getSeverity())
                .reason(evaluationResult.getSummaryReason())
                .triggeredRules(evaluationResult.getTriggeredRuleCodes())
                .build();

        FraudAlert savedAlert = fraudAlertService.save(alert);

        return fraudMapper.toFraudEvaluationResponse(savedAlert);
    }

    /**
     * Enriches transaction with additional data needed by complex rules.
     * All DB calls are centralized here.
     */
    private FraudContext enrichContext(Transaction transaction) {
        LocalDateTime tenMinutesAgo = transaction.getTimestamp().minusMinutes(10);

        long recentCount = transactionRepository.countRecentTransactions(
                transaction.getCustomerId(), tenMinutesAgo);

        boolean isDuplicate = transactionRepository.existsDuplicateTransaction(
                transaction.getCustomerId(),
                transaction.getAmount(),
                transaction.getMerchant(),
                transaction.getTimestamp());

        return FraudContext.builder()
                .transaction(transaction)
                .recentTransactionCount(recentCount)
                .isDuplicateTransaction(isDuplicate)
                .build();
    }

    @Transactional(readOnly = true)
    public List<FraudAlertResponse> getFlaggedAlerts() {
        return fraudAlertService.getFlaggedAlerts();
    }
}
