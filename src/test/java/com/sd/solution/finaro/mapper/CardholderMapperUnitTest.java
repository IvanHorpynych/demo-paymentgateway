package com.sd.solution.finaro.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import com.sd.solution.finaro.dto.CardholderDto;
import com.sd.solution.finaro.entity.Cardholder;
import com.sd.solution.finaro.testutils.TestCardholder;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = {CardholderMapperImpl.class})
class CardholderMapperUnitTest {

    @Autowired
    private CardholderMapper mapper;

    @Test
    void whenCardholderToCardholderDto_thenWorksCorrect() {
        Cardholder cardholder = TestCardholder.getCardholder();

        CardholderDto result = mapper
                .cardholderToCardholderDto(cardholder);

        assertThat(result.getEmail()).isEqualTo(cardholder.getEmail());
        assertThat(result.getName()).isEqualTo(cardholder.getName());
    }

    @Test
    void whenCardholderDtoToCardholder_thenWorksCorrect() {
        CardholderDto cardholderDto = TestCardholder.getCardholderDto();

        Cardholder result = mapper
                .cardholderDtoToCardholder(cardholderDto);

        assertThat(result.getEmail()).isEqualTo(cardholderDto.getEmail());
        assertThat(result.getName()).isEqualTo(cardholderDto.getName());
    }
}