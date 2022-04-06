package com.sd.solution.finaro.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sd.solution.finaro.dto.TransactionDto;
import java.io.FileWriter;
import java.io.IOException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
@Aspect
public class AuditService {

    private final ObjectMapper objectMapper;

    @Value("${config.audit.filepath}")
    private String filepath;

    @AfterReturning(pointcut = "execution(* com.sd.solution.finaro.service.TransactionService.persistTransaction(..))", returning = "transactionDto")
    public void auditLog(TransactionDto transactionDto) {
        try (FileWriter file = new FileWriter(filepath, true)) {
            String jsonString = objectToJsonString(transactionDto);
            file.write(System.lineSeparator());
            file.write(jsonString);
            log.info("Audit is successfully finished");
        } catch (IOException e) {
            log.warn("Audit service can not log existed result: {}", e.getMessage());
        }
    }

    private String objectToJsonString(Object obj) throws JsonProcessingException {
        return objectMapper.writeValueAsString(obj);
    }
}
