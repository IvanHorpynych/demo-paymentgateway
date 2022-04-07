package com.sd.solution.finaro.testutils;

import com.sd.solution.finaro.dto.TransactionDto;
import com.sd.solution.finaro.entity.Transaction;
import java.math.BigDecimal;
import lombok.experimental.UtilityClass;

@UtilityClass
public class TestTransaction {

    public Long INVOICE = 1L;
    public String CURRENCY = "USD";
    public BigDecimal AMOUNT = BigDecimal.valueOf(24);

    public TransactionDto getTransactionDto() {
        return TransactionDto.builder()
                .invoice(INVOICE)
                .currency(CURRENCY)
                .amount(AMOUNT)
                .card(TestCard.getCardDto())
                .cardholder(TestCardholder.getCardholderDto())
                .build();
    }

    public Transaction getTransaction() {
        return Transaction.builder()
                .invoice(INVOICE)
                .currency(CURRENCY)
                .amount(AMOUNT)
                .card(TestCard.getCard())
                .cardholder(TestCardholder.getCardholder())
                .build();
    }
}
