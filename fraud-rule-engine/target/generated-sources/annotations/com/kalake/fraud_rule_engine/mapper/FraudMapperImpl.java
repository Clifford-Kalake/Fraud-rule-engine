package com.kalake.fraud_rule_engine.mapper;

import com.kalake.fraud_rule_engine.controller.dto.FraudAlertResponse;
import com.kalake.fraud_rule_engine.controller.dto.FraudEvaluationResponse;
import com.kalake.fraud_rule_engine.controller.dto.TransactionRequest;
import com.kalake.fraud_rule_engine.domain.FraudAlert;
import com.kalake.fraud_rule_engine.domain.Transaction;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-04T16:44:15+0200",
    comments = "version: 1.6.0, compiler: javac, environment: Java 17.0.12 (Oracle Corporation)"
)
@Component
public class FraudMapperImpl implements FraudMapper {

    @Override
    public Transaction toTransaction(TransactionRequest request) {
        if ( request == null ) {
            return null;
        }

        Transaction.TransactionBuilder transaction = Transaction.builder();

        transaction.customerId( request.getCustomerId() );
        transaction.amount( request.getAmount() );
        transaction.timestamp( request.getTimestamp() );
        transaction.merchant( request.getMerchant() );
        transaction.category( request.getCategory() );
        transaction.description( request.getDescription() );
        transaction.ipAddress( request.getIpAddress() );

        return transaction.build();
    }

    @Override
    public FraudEvaluationResponse toFraudEvaluationResponse(FraudAlert alert) {
        if ( alert == null ) {
            return null;
        }

        FraudEvaluationResponse.FraudEvaluationResponseBuilder fraudEvaluationResponse = FraudEvaluationResponse.builder();

        fraudEvaluationResponse.alertId( alert.getAlertId() );
        fraudEvaluationResponse.transactionId( alert.getTransactionId() );
        fraudEvaluationResponse.customerId( alert.getCustomerId() );
        fraudEvaluationResponse.amount( alert.getAmount() );
        fraudEvaluationResponse.timestamp( alert.getTimestamp() );
        fraudEvaluationResponse.merchant( alert.getMerchant() );
        fraudEvaluationResponse.finalDecision( alert.getFinalDecision() );
        fraudEvaluationResponse.severity( alert.getSeverity() );
        fraudEvaluationResponse.reason( alert.getReason() );
        Set<String> set = alert.getTriggeredRules();
        if ( set != null ) {
            fraudEvaluationResponse.triggeredRules( new LinkedHashSet<String>( set ) );
        }
        fraudEvaluationResponse.evaluatedAt( alert.getEvaluatedAt() );

        return fraudEvaluationResponse.build();
    }

    @Override
    public FraudAlertResponse toFraudAlertResponse(FraudAlert alert) {
        if ( alert == null ) {
            return null;
        }

        FraudAlertResponse.FraudAlertResponseBuilder fraudAlertResponse = FraudAlertResponse.builder();

        fraudAlertResponse.alertId( alert.getAlertId() );
        fraudAlertResponse.transactionId( alert.getTransactionId() );
        fraudAlertResponse.customerId( alert.getCustomerId() );
        fraudAlertResponse.amount( alert.getAmount() );
        fraudAlertResponse.timestamp( alert.getTimestamp() );
        fraudAlertResponse.finalDecision( alert.getFinalDecision() );
        fraudAlertResponse.severity( alert.getSeverity() );
        Set<String> set = alert.getTriggeredRules();
        if ( set != null ) {
            fraudAlertResponse.triggeredRules( new LinkedHashSet<String>( set ) );
        }

        return fraudAlertResponse.build();
    }

    @Override
    public List<FraudAlertResponse> toFraudAlertResponseList(List<FraudAlert> alerts) {
        if ( alerts == null ) {
            return null;
        }

        List<FraudAlertResponse> list = new ArrayList<FraudAlertResponse>( alerts.size() );
        for ( FraudAlert fraudAlert : alerts ) {
            list.add( toFraudAlertResponse( fraudAlert ) );
        }

        return list;
    }
}
