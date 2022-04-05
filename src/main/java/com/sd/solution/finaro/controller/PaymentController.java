package com.sd.solution.finaro.controller;

import com.sd.solution.finaro.dto.PaymentDto;
import com.sd.solution.finaro.dto.ResponseDto;
import javax.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payment")
@Slf4j
public class PaymentController {

    @PostMapping
    public ResponseDto submitPayment(@Valid @RequestBody PaymentDto paymentDto) {
        log.info(paymentDto.toString());
        return new ResponseDto(true, null);
    }

}
