package com.sd.solution.finaro.validation.validator;

import com.sd.solution.finaro.validation.annotation.CheckCurrency;
import java.util.Currency;
import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class CurrencyValidator implements
        ConstraintValidator<CheckCurrency, String> {

    @Override
    public boolean isValid(String currencyValue,
            ConstraintValidatorContext cxt) {
        try {
            Currency.getInstance(currencyValue);
            return true;
        } catch (IllegalArgumentException e) {
            log.warn("Provided invalid code of currency: {}", currencyValue);
            return false;
        }
    }
}
