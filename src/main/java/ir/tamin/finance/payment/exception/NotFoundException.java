package ir.tamin.finance.payment.exception;

import org.apache.logging.log4j.util.Strings;
import org.springframework.http.HttpStatus;

public class NotFoundException extends ApplicationException {

    public NotFoundException(String messageKey, Object[] args) {
        super(messageKey, args, HttpStatus.NOT_FOUND);
    }

    public NotFoundException(String messageKey) {
        super(messageKey, Strings.EMPTY_ARRAY, HttpStatus.NOT_FOUND);
    }
}
