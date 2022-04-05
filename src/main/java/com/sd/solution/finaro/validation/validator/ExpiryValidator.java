package com.sd.solution.finaro.validation.validator;

import static java.time.temporal.ChronoField.DAY_OF_MONTH;

import com.sd.solution.finaro.validation.annotation.CheckExpiry;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;
import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ExpiryValidator implements
        ConstraintValidator<CheckExpiry, String> {

    private static final DateTimeFormatter DATE_FORMATTER =
            new DateTimeFormatterBuilder()
                    .appendPattern("MMyy")
                    .parseDefaulting(DAY_OF_MONTH, 31)
                    .toFormatter();

    @Override
    public boolean isValid(String expiryValue,
            ConstraintValidatorContext cxt) {
        try {
            LocalDate providedDate = LocalDate.parse(expiryValue, DATE_FORMATTER);
            return providedDate.isAfter(LocalDate.now());
        } catch (DateTimeParseException e) {
            log.warn("Can not parse provided expiry date: {}", expiryValue);
            return false;
        }
    }
}
