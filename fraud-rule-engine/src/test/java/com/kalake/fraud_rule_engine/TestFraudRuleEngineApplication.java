package com.kalake.fraud_rule_engine;

import org.springframework.boot.SpringApplication;

public class TestFraudRuleEngineApplication {

	public static void main(String[] args) {
		SpringApplication.from(FraudRuleEngineApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
