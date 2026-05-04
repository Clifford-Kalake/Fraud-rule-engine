package com.kalake.fraud_rule_engine.mapper;

import com.kalake.fraud_rule_engine.controller.dto.FraudAlertResponse;
import com.kalake.fraud_rule_engine.controller.dto.FraudEvaluationResponse;
import com.kalake.fraud_rule_engine.controller.dto.TransactionRequest;
import com.kalake.fraud_rule_engine.domain.FraudAlert;
import com.kalake.fraud_rule_engine.domain.Transaction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

import java.util.List;

/**
 * MapStruct mapper for all domain <-> DTO conversions.
 * Centralizes all mapping logic and keeps services clean.
 */
@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface FraudMapper {

    @Mapping(target = "transactionId", ignore = true)
    Transaction toTransaction(TransactionRequest request);

    FraudEvaluationResponse toFraudEvaluationResponse(FraudAlert alert);

    FraudAlertResponse toFraudAlertResponse(FraudAlert alert);

    List<FraudAlertResponse> toFraudAlertResponseList(List<FraudAlert> alerts);
}