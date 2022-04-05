package com.sd.solution.finaro.exception;

import lombok.Getter;

@Getter
public class InvoiceNotFoundException extends RuntimeException {

    private final Long invoice;

    public InvoiceNotFoundException(Long invoice) {
        this.invoice = invoice;
    }

}
