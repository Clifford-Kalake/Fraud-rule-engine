package com.kalake.fraud_rule_engine.controller;

import com.kalake.fraud_rule_engine.controller.dto.FraudAlertResponse;
import com.kalake.fraud_rule_engine.controller.dto.FraudEvaluationResponse;
import com.kalake.fraud_rule_engine.controller.dto.TransactionRequest;
import com.kalake.fraud_rule_engine.service.FraudEvaluationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Main REST API for the Fraud Rule Engine.
 */
@Tag(name = "Fraud Engine", description = "Fraud detection and alert management API")
@RestController
@RequestMapping("/api/v1/fraud")
@RequiredArgsConstructor
public class FraudController {

    private final FraudEvaluationService fraudEvaluationService;

    @Operation(summary = "Evaluate transaction for fraud")
    @PostMapping("/evaluate")
    @ResponseStatus(HttpStatus.CREATED)
    public FraudEvaluationResponse evaluateTransaction(
            @Valid @RequestBody TransactionRequest request) {
        return fraudEvaluationService.evaluateTransaction(request);
    }

    @Operation(summary = "Get all flagged fraud alerts")
    @GetMapping("/alerts")
    public List<FraudAlertResponse> getFlaggedAlerts() {
        return fraudEvaluationService.getFlaggedAlerts();
    }
}
