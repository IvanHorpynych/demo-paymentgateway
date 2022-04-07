package com.sd.solution.finaro.dto;

import static com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.sd.solution.finaro.validation.SecondOrder;
import com.sd.solution.finaro.validation.ThirdOrder;
import com.sd.solution.finaro.validation.annotation.CheckExpiry;
import javax.validation.GroupSequence;
import javax.validation.constraints.Digits;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@GroupSequence({CardDto.class, SecondOrder.class, ThirdOrder.class})
public class CardDto {

    @NotBlank(message = "Card pan is required.")
    @Size(min = 16, max = 16, message = "Card pan length should be 16")
    @Digits(integer = 16, fraction = 0, message = "Card pan field allows only digit character", groups = SecondOrder.class)
    private String pan;

    @NotBlank(message = "Card expiry is required.")
    @Size(min = 4, max = 4, message = "Card expiry length should be 4")
    @Digits(integer = 4, fraction = 0, message = "Card expiry field allows only digit character", groups = SecondOrder.class)
    @CheckExpiry(groups = ThirdOrder.class)
    private String expiry;

    @NotBlank(message = "Card cvv is required.")
    @Size(min = 3, max = 3, message = "Card cvv length should be 3")
    @Digits(integer = 3, fraction = 0, message = "Card cvv field allows only digit character", groups = SecondOrder.class)
    @JsonInclude(NON_NULL)
    private String cvv;

}
