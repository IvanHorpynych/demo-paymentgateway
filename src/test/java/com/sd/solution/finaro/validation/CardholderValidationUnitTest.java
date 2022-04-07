package com.sd.solution.finaro.validation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

import com.sd.solution.finaro.dto.CardholderDto;
import com.sd.solution.finaro.testutils.TestCardholder;
import java.util.Set;
import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import javax.validation.Validator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CardholderValidationUnitTest {

    private static final Validator validator = Validation.buildDefaultValidatorFactory()
            .getValidator();

    private CardholderDto cardholderDto;

    @BeforeEach
    void setUp() {
        cardholderDto = TestCardholder.getCardholderDto();
    }

    @Test
    void allAcceptable_thenShouldNotGiveConstraintViolations() {
        Set<ConstraintViolation<CardholderDto>> violations = validator
                .validate(cardholderDto);

        assertThat(violations).isEmpty();
    }

    @Test
    void allNull_thenShouldGiveConstraintViolations() {
        Set<ConstraintViolation<CardholderDto>> violations = validator
                .validate(new CardholderDto());

        assertThat(violations)
                .extracting("propertyPath.currentLeafNode.name", "interpolatedMessage", "value")
                .containsExactlyInAnyOrder(
                        tuple("name", "Cardholder name is required.", null),
                        tuple("email", "Cardholder email is required.", null));
    }

    @Test
    void invalidEmail_thenShouldGiveConstraintViolations() {
        var email = "test.com";

        cardholderDto.setEmail(email);

        Set<ConstraintViolation<CardholderDto>> violations = validator
                .validate(cardholderDto);

        assertThat(violations)
                .extracting("propertyPath.currentLeafNode.name", "interpolatedMessage", "value")
                .containsExactlyInAnyOrder(
                        tuple("email", "Invalid cardholder email format.", email));
    }

}
