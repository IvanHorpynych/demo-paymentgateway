package com.sd.solution.finaro.validation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

import com.sd.solution.finaro.dto.CardDto;
import com.sd.solution.finaro.testutils.TestCard;
import java.util.Set;
import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import javax.validation.Validator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CardValidationUnitTest {

    private static final Validator validator = Validation.buildDefaultValidatorFactory()
            .getValidator();

    private CardDto cardDto;

    @BeforeEach
    void setUp() {
        cardDto = TestCard.getCardDto();
    }

    @Test
    void allAcceptable_thenShouldNotGiveConstraintViolations() {
        Set<ConstraintViolation<CardDto>> violations = validator
                .validate(cardDto);

        assertThat(violations).isEmpty();
    }

    @Test
    void allNull_thenShouldGiveConstraintViolations() {
        Set<ConstraintViolation<CardDto>> violations = validator
                .validate(new CardDto());

        assertThat(violations)
                .extracting("propertyPath.currentLeafNode.name", "interpolatedMessage", "value")
                .containsExactlyInAnyOrder(
                        tuple("pan", "Card pan is required.", null),
                        tuple("expiry", "Card expiry is required.", null),
                        tuple("cvv", "Card cvv is required.", null));
    }

    @Test
    void invalidLength_thenShouldGiveConstraintViolations() {
        var cvv = "1234";
        var expiry = "12345";
        var pan = "1".repeat(20);

        CardDto cardDto = new CardDto();
        cardDto.setCvv(cvv);
        cardDto.setExpiry(expiry);
        cardDto.setPan(pan);

        Set<ConstraintViolation<CardDto>> violations = validator
                .validate(cardDto);

        assertThat(violations)
                .extracting("propertyPath.currentLeafNode.name", "interpolatedMessage", "value")
                .containsExactlyInAnyOrder(
                        tuple("pan", "Card pan length should be 16", pan),
                        tuple("expiry", "Card expiry length should be 4", expiry),
                        tuple("cvv", "Card cvv length should be 3", cvv));
    }

    @Test
    void invalidCharacter_thenShouldGiveConstraintViolations() {
        var cvv = "12T";
        var expiry = "062T";
        var pan = "1".repeat(15) + "T";

        CardDto cardDto = new CardDto();
        cardDto.setCvv(cvv);
        cardDto.setExpiry(expiry);
        cardDto.setPan(pan);

        Set<ConstraintViolation<CardDto>> violations = validator
                .validate(cardDto);

        assertThat(violations)
                .extracting("propertyPath.currentLeafNode.name", "interpolatedMessage", "value")
                .containsExactlyInAnyOrder(
                        tuple("pan", "Card pan field allows only digit character", pan),
                        tuple("expiry", "Card expiry field allows only digit character", expiry),
                        tuple("cvv", "Card cvv field allows only digit character", cvv));
    }

    @Test
    void invalidExpiry_thenShouldGiveConstraintViolations() {
        var expiry = "0620";

        CardDto cardDto = TestCard.getCardDto();
        cardDto.setExpiry(expiry);

        Set<ConstraintViolation<CardDto>> violations = validator
                .validate(cardDto);

        assertThat(violations)
                .extracting("propertyPath.currentLeafNode.name", "interpolatedMessage", "value")
                .containsExactlyInAnyOrder(
                        tuple("expiry", "Payment card is expired.", expiry));
    }

}
