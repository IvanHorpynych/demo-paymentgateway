package com.sd.solution.finaro.processor;

import static org.assertj.core.api.Assertions.assertThat;

import com.sd.solution.finaro.dto.CardDto;
import com.sd.solution.finaro.testutils.TestCard;
import org.junit.jupiter.api.Test;

class CardProcessorUnitTest {

    @Test
    void whenSanitizeCardDto_shouldMarkField() {
        CardDto cardDto = TestCard.getCardDto();
        CardProcessor.sanitize(cardDto);

        assertThat(cardDto.getExpiry()).isEqualTo("*".repeat(TestCard.EXPIRY.length()));
        assertThat(cardDto.getPan()).isEqualTo("*".repeat(12) + TestCard.PAN.substring(12));
        assertThat(cardDto.getCvv()).isNull();
    }

}
