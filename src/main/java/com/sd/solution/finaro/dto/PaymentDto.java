package com.sd.solution.finaro.dto;

import java.math.BigDecimal;
import java.util.Currency;
import lombok.Data;

@Data
public class PaymentDto {

    private Long invoice;
    private BigDecimal amount;
    private Currency currency;
    private CardholderDto cardholder;
    private CardDto card;

}
