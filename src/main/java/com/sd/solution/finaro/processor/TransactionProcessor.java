package com.sd.solution.finaro.processor;

import com.sd.solution.finaro.dto.TransactionDto;
import lombok.experimental.UtilityClass;

@UtilityClass
public class TransactionProcessor {

    public void sanitize(TransactionDto transactionDto) {
        CardholderProcessor.sanitize(transactionDto.getCardholder());
        CardProcessor.sanitize(transactionDto.getCard());
    }

}
