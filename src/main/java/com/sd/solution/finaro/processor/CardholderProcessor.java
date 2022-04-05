package com.sd.solution.finaro.processor;

import com.sd.solution.finaro.dto.CardholderDto;
import lombok.experimental.UtilityClass;

@UtilityClass
public class CardholderProcessor {

    public void sanitize(CardholderDto cardholderDto) {
        cardholderDto.setName(SanitizeUtils.maskString(cardholderDto.getName(), 0,
                cardholderDto.getName().length(), '*'));
    }

}
