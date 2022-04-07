package com.sd.solution.finaro.validation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

import com.sd.solution.finaro.dto.TransactionDto;
import com.sd.solution.finaro.testutils.TestTransaction;
import java.math.BigDecimal;
import java.util.Set;
import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import javax.validation.Validator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TransactionValidationUnitTest {

    private static final Validator validator = Validation.buildDefaultValidatorFactory()
            .getValidator();

    private TransactionDto transactionDto;

    @BeforeEach
    void setUp() {
        transactionDto = TestTransaction.getTransactionDto();
    }

    @Test
    void allAcceptable_thenShouldNotGiveConstraintViolations() {
        Set<ConstraintViolation<TransactionDto>> violations = validator
                .validate(transactionDto);

        assertThat(violations).isEmpty();
    }

    @Test
    void allNull_thenShouldGiveConstraintViolations() {
        Set<ConstraintViolation<TransactionDto>> violations = validator
                .validate(new TransactionDto());

        assertThat(violations)
                .extracting("propertyPath.currentLeafNode.name", "interpolatedMessage", "value")
                .containsExactlyInAnyOrder(
                        tuple("currency", "Currency is required.", null),
                        tuple("cardholder", "Cardholder is required.", null),
                        tuple("amount", "Amount is required.", null),
                        tuple("card", "Card is required.", null),
                        tuple("invoice", "Invoice is required.", null));
    }

    @Test
    void negativeNumber_thenShouldGiveConstraintViolations() {
        var invoice = -1L;
        var amount = BigDecimal.valueOf(invoice);

        transactionDto.setInvoice(invoice);
        transactionDto.setAmount(amount);

        Set<ConstraintViolation<TransactionDto>> violations = validator
                .validate(transactionDto);

        assertThat(violations)
                .extracting("propertyPath.currentLeafNode.name", "interpolatedMessage", "value")
                .containsExactlyInAnyOrder(
                        tuple("amount", "Amount should be a positive or zero.", amount),
                        tuple("invoice", "Invoice number must be positive.", invoice));
    }

    @Test
    void invalidCurrency_thenShouldGiveConstraintViolations() {
        var currency = "test";

        transactionDto.setCurrency(currency);

        Set<ConstraintViolation<TransactionDto>> violations = validator
                .validate(transactionDto);

        assertThat(violations)
                .extracting("propertyPath.currentLeafNode.name", "interpolatedMessage", "value")
                .containsExactlyInAnyOrder(
                        tuple("currency", "Provided invalid code of currency.", currency));
    }

}
