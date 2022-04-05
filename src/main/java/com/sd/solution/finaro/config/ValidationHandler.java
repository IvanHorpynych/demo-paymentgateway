package com.sd.solution.finaro.config;

import com.sd.solution.finaro.dto.ResponseDto;
import com.sd.solution.finaro.exception.InvoiceNotFoundException;
import com.sd.solution.finaro.exception.NotUniqueInvoiceException;
import java.util.HashMap;
import java.util.Map;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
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

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(NotUniqueInvoiceException.class)
    public ResponseEntity<Object> handleNotUniqueInvoice(NotUniqueInvoiceException ex) {
        var errors =
                Map.of("invoice", String.format("Not unique invoice: %s", ex.getInvoice()));
        return new ResponseEntity<>(new ResponseDto(false, errors), HttpStatus.BAD_REQUEST);
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(InvoiceNotFoundException.class)
    public ResponseEntity<Object> handleInvoiceNotFound(InvoiceNotFoundException ex) {
        var errors =
                Map.of("invoice", String.format("Invoice not found: %s", ex.getInvoice()));
        return new ResponseEntity<>(new ResponseDto(false, errors), HttpStatus.BAD_REQUEST);
    }

    private String trimFieldName(String fieldName) {
        return fieldName.contains(DOT_CHARACTER)
                ? fieldName.substring(fieldName.lastIndexOf(DOT_CHARACTER) + 1)
                : fieldName;
    }
}
