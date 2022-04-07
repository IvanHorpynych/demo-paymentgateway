package com.sd.solution.finaro.dto;

import static com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.Map;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResponseDto {

    public ResponseDto(Boolean approved) {
        this.approved = approved;
    }

    private Boolean approved;

    @JsonInclude(NON_NULL)
    private Map<String, String> errors;
}
