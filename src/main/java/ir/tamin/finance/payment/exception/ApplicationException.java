package ir.tamin.finance.payment.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class ApplicationException extends RuntimeException {

    private String messageKey;
    private Object[] args;
    private HttpStatus StatusCode;

    public ApplicationException(String messageKey, Object[] args, HttpStatus statusCode) {
        this.messageKey = messageKey;
        this.args = args;
        this.StatusCode = statusCode;
    }

    public ApplicationException() {
    }
}
