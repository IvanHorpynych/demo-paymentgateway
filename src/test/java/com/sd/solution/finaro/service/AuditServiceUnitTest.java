package com.sd.solution.finaro.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sd.solution.finaro.dto.TransactionDto;
import com.sd.solution.finaro.testutils.TestTransaction;
import java.io.File;
import java.util.Scanner;
import lombok.SneakyThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

class AuditServiceUnitTest {

    private static final String filepath = "test.log";

    private static final ObjectMapper objectMapper = new ObjectMapper();

    private AuditService auditService;

    @BeforeEach
    void init() {
        auditService = new AuditService(objectMapper);
        ReflectionTestUtils.setField(auditService, "filepath", filepath);
    }

    @SneakyThrows
    @Test
    void audit_shouldCreateFile() {
        TransactionDto transactionDto = TestTransaction.getTransactionDto();
        auditService.auditLog(transactionDto);
        File result = new File(filepath);
        assertThat(result).exists();

        Scanner scanner = new Scanner(result);
        scanner.nextLine();

        assertThat(scanner.nextLine()).isEqualTo(objectMapper.writeValueAsString(transactionDto));

        scanner.close();
        assertThat(result.delete()).isTrue();
    }

}
