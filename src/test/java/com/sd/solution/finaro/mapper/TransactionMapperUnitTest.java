package com.sd.solution.finaro.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import com.sd.solution.finaro.dto.TransactionDto;
import com.sd.solution.finaro.entity.Transaction;
import com.sd.solution.finaro.testutils.TestTransaction;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = {TransactionMapperImpl.class, CardholderMapperImpl.class,
        CardMapperImpl.class})
class TransactionMapperUnitTest {

    @Autowired
    private TransactionMapper mapper;

    @Test
    void whenTransactionToTransactionDto_thenWorksCorrect() {
        Transaction transaction = TestTransaction.getTransaction();

        TransactionDto result = mapper
                .transactionToTransactionDto(transaction);

        assertThat(result.getInvoice()).isEqualTo(transaction.getInvoice());
        assertThat(result.getAmount()).isEqualTo(transaction.getAmount());
        assertThat(result.getCurrency()).isEqualTo(transaction.getCurrency());
        assertThat(result.getCardholder()).isNotNull();
        assertThat(result.getCard()).isNotNull();
    }

    @Test
    void whenTransactionDtoToTransaction_thenWorksCorrect() {
        TransactionDto transactionDto = TestTransaction.getTransactionDto();

        Transaction result = mapper
                .transactionDtoToTransaction(transactionDto);

        assertThat(result.getInvoice()).isEqualTo(transactionDto.getInvoice());
        assertThat(result.getAmount()).isEqualTo(transactionDto.getAmount());
        assertThat(result.getCurrency()).isEqualTo(transactionDto.getCurrency());
        assertThat(result.getCardholder()).isNotNull();
        assertThat(result.getCard()).isNotNull();
    }
}