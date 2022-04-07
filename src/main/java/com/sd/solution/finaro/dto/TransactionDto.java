package com.sd.solution.finaro.dto;

import com.sd.solution.finaro.validation.SecondOrder;
import com.sd.solution.finaro.validation.annotation.CheckCurrency;
import java.math.BigDecimal;
import javax.validation.GroupSequence;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import javax.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@GroupSequence({TransactionDto.class, SecondOrder.class})
public class TransactionDto {

    @NotNull(message = "Invoice is required.")
    @Positive(message = "Invoice number must be positive.")
    private Long invoice;

    @NotNull(message = "Amount is required.")
    @PositiveOrZero(message = "Amount should be a positive or zero.")
    private BigDecimal amount;

    @NotBlank(message = "Currency is required.")
    @CheckCurrency(groups = SecondOrder.class)
    private String currency;

    @NotNull(message = "Cardholder is required.")
    @Valid
    private CardholderDto cardholder;

    @NotNull(message = "Card is required.")
    @Valid
    private CardDto card;

}
