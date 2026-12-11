package dev.gustavovs.maisspringsecurity.exception.exceptions;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class PaymentIsAlreadyDone extends RuntimeException {

    private final HttpStatus httpStatus = HttpStatus.ALREADY_REPORTED;

    public PaymentIsAlreadyDone() {
        super("Payment is already confirmed.");
    }
}
