package com.sd.solution.finaro.processor;

import static org.assertj.core.api.Assertions.assertThat;

import com.sd.solution.finaro.dto.TransactionDto;
import com.sd.solution.finaro.testutils.TestCard;
import com.sd.solution.finaro.testutils.TestCardholder;
import com.sd.solution.finaro.testutils.TestTransaction;
import org.junit.jupiter.api.Test;

class TransactionProcessorUnitTest {

    @Test
    void whenSanitizeTransactionDto_shouldMarkField() {
        TransactionDto transactionDto = TestTransaction.getTransactionDto();
        TransactionDto result = TransactionProcessor.sanitize(transactionDto);

        assertThat(result.getCurrency()).isEqualTo(transactionDto.getCurrency());
        assertThat(result.getAmount()).isEqualTo(transactionDto.getAmount());
        assertThat(result.getInvoice()).isEqualTo(transactionDto.getInvoice());

        assertThat(result.getCard().getExpiry()).isEqualTo("*".repeat(TestCard.EXPIRY.length()));
        assertThat(result.getCard().getPan()).isEqualTo(
                "*".repeat(12) + TestCard.PAN.substring(12));
        assertThat(result.getCard().getCvv()).isNull();

        assertThat(result.getCardholder().getName()).isEqualTo(
                "*".repeat(TestCardholder.NAME.length()));
        assertThat(result.getCardholder().getEmail()).isEqualTo(
                transactionDto.getCardholder().getEmail());
    }

}
