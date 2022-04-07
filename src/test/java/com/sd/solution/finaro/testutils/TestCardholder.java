package com.sd.solution.finaro.testutils;

import com.sd.solution.finaro.dto.CardholderDto;
import com.sd.solution.finaro.entity.Cardholder;
import lombok.experimental.UtilityClass;

@UtilityClass
public class TestCardholder {

    public String NAME = "Test Name";
    public String EMAIL = "email@domain.com";

    public CardholderDto getCardholderDto() {
        return CardholderDto.builder()
                .name(NAME)
                .email(EMAIL)
                .build();
    }

    public Cardholder getCardholder() {
        return Cardholder.builder()
                .name(NAME)
                .email(EMAIL)
                .build();
    }

}
