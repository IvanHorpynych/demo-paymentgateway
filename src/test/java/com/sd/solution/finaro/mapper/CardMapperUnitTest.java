package com.sd.solution.finaro.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import com.sd.solution.finaro.dto.CardDto;
import com.sd.solution.finaro.entity.Card;
import com.sd.solution.finaro.testutils.TestCard;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = {CardMapperImpl.class})
class CardMapperUnitTest {

    @Autowired
    private CardMapper mapper;

    @Test
    void whenCardToCardDto_thenWorksCorrect() {
        Card card = TestCard.getCard();

        CardDto result = mapper
                .cardToCardDto(card);

        assertThat(result.getPan()).isEqualTo(card.getPan());
        assertThat(result.getCvv()).isEqualTo(card.getCvv());
        assertThat(result.getExpiry()).isEqualTo(card.getExpiry());

    }

    @Test
    void whenCardDtoToCard_thenWorksCorrect() {
        CardDto cardDto = TestCard.getCardDto();

        Card result = mapper
                .cardDtoToCard(cardDto);

        assertThat(result.getPan()).isEqualTo(cardDto.getPan());
        assertThat(result.getCvv()).isEqualTo(cardDto.getCvv());
        assertThat(result.getExpiry()).isEqualTo(cardDto.getExpiry());

    }
}