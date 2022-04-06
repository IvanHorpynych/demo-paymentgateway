package com.sd.solution.finaro.processor;

import com.sd.solution.finaro.dto.CardDto;
import lombok.experimental.UtilityClass;

@UtilityClass
public class CardProcessor {

    public void sanitize(CardDto cardDto) {
        cardDto.setPan(SanitizeUtils.maskString(cardDto.getPan(), 0, 12, '*'));
        cardDto.setExpiry(
                SanitizeUtils.maskString(
                        cardDto.getExpiry(), 0, cardDto.getExpiry().length(), '*'));
        cardDto.setCvv(null);
    }

}
