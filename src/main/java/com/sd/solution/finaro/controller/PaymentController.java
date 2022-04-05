package com.sd.solution.finaro.controller;

import com.sd.solution.finaro.dto.ResponseDto;
import com.sd.solution.finaro.dto.TransactionDto;
import com.sd.solution.finaro.service.TransactionService;
import javax.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payment")
@Slf4j
@RequiredArgsConstructor
public class PaymentController {

    private final TransactionService transactionService;

    @PostMapping
    public ResponseDto submitPayment(@Valid @RequestBody TransactionDto transactionDto) {
        log.info("Received transaction: {}", transactionDto);
        transactionService.persistTransaction(transactionDto);
        return new ResponseDto(true);
    }

    @GetMapping("/{invoice}")
    public TransactionDto retrievePriorTransaction(@PathVariable Long invoice) {
        log.info("Retrieve transaction by invoice: {}", invoice);
        return transactionService.getTransaction(invoice);
    }

}
