package com.sd.solution.finaro.mapper;

import com.sd.solution.finaro.dto.CardDto;
import com.sd.solution.finaro.entity.Card;
import org.mapstruct.Mapper;
import org.mapstruct.NullValueCheckStrategy;

@Mapper(componentModel = "spring",
        nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface CardMapper {

    CardDto cardToCardDto(Card card);

    Card cardDtoToCard(CardDto cardDto);
}
