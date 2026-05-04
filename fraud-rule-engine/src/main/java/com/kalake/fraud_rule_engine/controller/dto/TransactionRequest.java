package com.kalake.fraud_rule_engine.controller.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Request DTO for submitting a transaction for fraud evaluation.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionRequest {

    @NotBlank(message = "Customer ID is required")
    @Schema(example = "CUST-12345")
    private String customerId;

    @Positive(message = "Amount must be positive")
    @NotNull(message = "Amount is required")
    @Schema(example = "1250.75")
    private BigDecimal amount;

    @NotNull(message = "Timestamp is required")
    @PastOrPresent(message = "Timestamp cannot be in the future")
    @Schema(example = "2026-04-30T19:15:30")
    private LocalDateTime timestamp;

    @NotBlank(message = "Merchant is required")
    @Schema(example = "Pick n Pay Sandton")
    private String merchant;

    @NotNull(message = "Category is required")
    private com.kalake.fraud_rule_engine.domain.enums.TransactionCategory category;

    @Size(max = 500)
    private String description;

    @Pattern(regexp = "^([0-9]{1,3}\\.){3}[0-9]{1,3}$", message = "Invalid IP address format")
    private String ipAddress;
}
