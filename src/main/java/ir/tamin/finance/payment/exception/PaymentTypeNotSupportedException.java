package ir.tamin.finance.payment.exception;

import org.springframework.http.HttpStatus;

import static ir.tamin.finance.payment.exception.ExceptionKeyMessages.PAYMENT_TYPE_NOT_SUPPORTED_EXCEPTION;

public class PaymentTypeNotSupportedException extends BusinessException {
    public PaymentTypeNotSupportedException() {
        super(PAYMENT_TYPE_NOT_SUPPORTED_EXCEPTION, HttpStatus.BAD_REQUEST);
    }

}
