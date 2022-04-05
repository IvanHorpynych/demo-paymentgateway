package com.sd.solution.finaro;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties
public class FinaroPaymentGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(FinaroPaymentGatewayApplication.class, args);
	}

}
