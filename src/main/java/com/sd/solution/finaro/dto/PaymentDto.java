package com.sd.solution.finaro.dto;

import com.sd.solution.finaro.validation.annotation.CheckCurrency;
import java.math.BigDecimal;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import javax.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class PaymentDto {

    @NotNull(message = "Invoice is required.")
    @Positive(message = "Invoice number must be positive.")
    private Long invoice;

    @NotNull(message = "Amount is required.")
    @PositiveOrZero(message = "Amount should be a positive.")
    private BigDecimal amount;

    @NotBlank(message = "Currency is required.")
    @CheckCurrency
    private String currency;

    @NotNull(message = "Cardholder is required.")
    @Valid
    private CardholderDto cardholder;

    @NotNull(message = "Card is required.")
    @Valid
    private CardDto card;

}
