package ir.tamin.finance.payment.exception;

import org.apache.logging.log4j.util.Strings;
import org.springframework.http.HttpStatus;

public class BadRequestException extends ApplicationException{

    public BadRequestException(String messageKey, Object... args) {
        super(messageKey, args, HttpStatus.BAD_REQUEST);
    }

    public BadRequestException(String messageKey) {
        super(messageKey, Strings.EMPTY_ARRAY, HttpStatus.BAD_REQUEST);
    }
}
