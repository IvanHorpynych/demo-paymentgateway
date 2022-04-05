package com.sd.solution.finaro.exception;

import lombok.Getter;

@Getter
public class NotUniqueInvoiceException extends RuntimeException {

    private final Long invoice;

    public NotUniqueInvoiceException(Long invoice) {
        this.invoice = invoice;
    }

}
