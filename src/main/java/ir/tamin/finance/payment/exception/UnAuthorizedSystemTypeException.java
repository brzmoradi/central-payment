package ir.tamin.finance.payment.exception;

import org.apache.logging.log4j.util.Strings;
import org.springframework.http.HttpStatus;

public class UnAuthorizedSystemTypeException extends ApplicationException {

    public UnAuthorizedSystemTypeException(String messageKey, Object... args) {
        super(messageKey, args, HttpStatus.UNAUTHORIZED);
    }

    public UnAuthorizedSystemTypeException(String messageKey) {
        super(messageKey, Strings.EMPTY_ARRAY, HttpStatus.UNAUTHORIZED);
    }


    public UnAuthorizedSystemTypeException() {
        super("system.type.unauthorized", Strings.EMPTY_ARRAY, HttpStatus.UNAUTHORIZED);
    }
}
