package com.sd.solution.finaro.processor;

import com.sd.solution.finaro.dto.TransactionDto;
import lombok.experimental.UtilityClass;

@UtilityClass
public class TransactionProcessor {

    public TransactionDto sanitize(TransactionDto transactionDto) {
        transactionDto.setAmount(transactionDto.getAmount().stripTrailingZeros());
        CardholderProcessor.sanitize(transactionDto.getCardholder());
        CardProcessor.sanitize(transactionDto.getCard());
        return transactionDto;
    }

}
