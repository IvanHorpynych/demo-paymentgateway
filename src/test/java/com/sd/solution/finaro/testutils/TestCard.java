package com.sd.solution.finaro.testutils;

import com.sd.solution.finaro.dto.CardDto;
import com.sd.solution.finaro.entity.Card;
import lombok.experimental.UtilityClass;

@UtilityClass
public class TestCard {

    public String PAN = "1200000000000001";
    public String EXPIRY = "0624";
    public String CVV = "782";

    public CardDto getCardDto() {
        return CardDto.builder()
                .pan(PAN)
                .expiry(EXPIRY)
                .cvv(CVV)
                .build();

    }

    public Card getCard() {
        return Card.builder()
                .pan(PAN)
                .expiry(EXPIRY)
                .cvv(CVV)
                .build();

    }

}
