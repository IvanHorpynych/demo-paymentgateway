package com.sd.solution.finaro.mapper;

import com.sd.solution.finaro.dto.TransactionDto;
import com.sd.solution.finaro.entity.Transaction;
import org.mapstruct.Mapper;
import org.mapstruct.NullValueCheckStrategy;

@Mapper(componentModel = "spring", uses = {CardMapper.class, CardholderMapper.class},
        nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface TransactionMapper {

    TransactionDto transactionToTransactionDto(Transaction transaction);

    Transaction transactionDtoToTransaction(TransactionDto transactionDto);

}
