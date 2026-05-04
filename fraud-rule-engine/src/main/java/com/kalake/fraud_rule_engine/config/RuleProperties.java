package com.kalake.fraud_rule_engine.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Externalized configuration for fraud rules.
 * Allows tuning thresholds without code changes.
 */
@Component
@ConfigurationProperties(prefix = "fraud.rules")
@Getter
@Setter
public class RuleProperties {

    private BigDecimal highAmountThreshold = new BigDecimal("10000.00");
    private int highFrequencyThreshold = 5;           // transactions in 10 minutes
    private int velocityWindowMinutes = 10;
}
