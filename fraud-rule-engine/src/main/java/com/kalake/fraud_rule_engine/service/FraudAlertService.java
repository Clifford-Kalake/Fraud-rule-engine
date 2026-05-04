package com.kalake.fraud_rule_engine.service;

import com.kalake.fraud_rule_engine.controller.dto.FraudAlertResponse;
import com.kalake.fraud_rule_engine.domain.FraudAlert;
import com.kalake.fraud_rule_engine.mapper.FraudMapper;
import com.kalake.fraud_rule_engine.repository.FraudAlertRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service responsible only for persistence and lifecycle operations on FraudAlert.
 */
@Service
@Transactional
@RequiredArgsConstructor
public class FraudAlertService {

    private final FraudAlertRepository fraudAlertRepository;
    private final FraudMapper fraudMapper;

    public FraudAlert save(FraudAlert fraudAlert) {
        return fraudAlertRepository.save(fraudAlert);
    }

    @Transactional(readOnly = true)
    public List<FraudAlertResponse> getFlaggedAlerts() {
        List<FraudAlert> alerts = fraudAlertRepository.findByFinalDecisionNotOrderByTimestampDesc(
                com.kalake.fraud_rule_engine.domain.enums.FraudDecision.ALLOW);

        return fraudMapper.toFraudAlertResponseList(alerts);
    }
}
