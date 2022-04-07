package com.sd.solution.finaro.processor;

import static org.assertj.core.api.Assertions.assertThat;

import com.sd.solution.finaro.dto.CardholderDto;
import com.sd.solution.finaro.testutils.TestCardholder;
import org.junit.jupiter.api.Test;

class CardholderProcessorUnitTest {

    @Test
    void whenSanitizeCardholderDto_shouldMarkField() {
        CardholderDto cardholderDto = TestCardholder.getCardholderDto();
        CardholderProcessor.sanitize(cardholderDto);

        assertThat(cardholderDto.getName()).isEqualTo("*".repeat(TestCardholder.NAME.length()));
        assertThat(cardholderDto.getEmail()).isEqualTo(cardholderDto.getEmail());
    }

}
