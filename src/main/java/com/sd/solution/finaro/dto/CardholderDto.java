package com.sd.solution.finaro.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CardholderDto {

    @NotBlank(message = "Cardholder name is required.")
    private String name;

    @NotBlank(message = "Cardholder email is required.")
    @Email(message = "Invalid cardholder email format.")
    private String email;

}
