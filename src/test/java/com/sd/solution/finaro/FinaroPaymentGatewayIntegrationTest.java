package com.sd.solution.finaro;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.sd.solution.finaro.dto.ResponseDto;
import com.sd.solution.finaro.dto.TransactionDto;
import com.sd.solution.finaro.processor.TransactionProcessor;
import com.sd.solution.finaro.testutils.TestTransaction;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.web.client.RestTemplate;

@ActiveProfiles("local")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class FinaroPaymentGatewayIntegrationTest {

	@LocalServerPort
	private int port;

	private String baseUrl = "http://localhost";

	private static RestTemplate restTemplate = null;

	@BeforeAll
	public static void init() {
		restTemplate = new RestTemplate();
	}

	@BeforeEach
	public void setUp() {
		baseUrl = baseUrl.concat(":").concat(port + "").concat("/api/payment/");
	}

	@Test
	void happyPath_sendPayment_shouldPersistTransaction() {
		TransactionDto transactionDto = TestTransaction.getTransactionDto();

		ResponseDto response = restTemplate.postForObject(
				baseUrl, transactionDto, ResponseDto.class);
		assertAll(
				() -> assertNotNull(response),
				() -> assertTrue(response.getApproved())
		);

		TransactionDto actual = restTemplate.getForObject(
				baseUrl.concat("/{invoice}"), TransactionDto.class, TestTransaction.INVOICE);
		assertAll(
				() -> assertNotNull(actual),
				() -> assertEquals(actual, TransactionProcessor.sanitize(transactionDto))
		);

	}

}
