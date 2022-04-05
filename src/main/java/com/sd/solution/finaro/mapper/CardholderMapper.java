package com.sd.solution.finaro.mapper;

import com.sd.solution.finaro.dto.CardholderDto;
import com.sd.solution.finaro.entity.Cardholder;
import org.mapstruct.Mapper;
import org.mapstruct.NullValueCheckStrategy;

@Mapper(componentModel = "spring",
        nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface CardholderMapper {

    CardholderDto cardholderToCardholderDto(Cardholder cardholder);

    Cardholder cardholderDtoToCardholder(CardholderDto cardholderDto);
}
