package com.sd.solution.finaro.config;

import com.sd.solution.finaro.dto.ResponseDto;
import java.util.HashMap;
import java.util.Map;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class ValidationHandler extends ResponseEntityExceptionHandler {

    private static final String DOT_CHARACTER = ".";

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex,
            HttpHeaders headers, HttpStatus status, WebRequest request) {

        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {

            String fieldName = ((FieldError) error).getField();
            String message = error.getDefaultMessage();
            errors.put(trimFieldName(fieldName), message);
        });
        return new ResponseEntity<>(new ResponseDto(false, errors), HttpStatus.BAD_REQUEST);
    }

    private String trimFieldName(String fieldName) {
        return fieldName.contains(DOT_CHARACTER)
                ? fieldName.substring(fieldName.lastIndexOf(DOT_CHARACTER) + 1)
                : fieldName;
    }
}
