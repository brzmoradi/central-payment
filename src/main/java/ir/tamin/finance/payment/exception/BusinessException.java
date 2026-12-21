package ir.tamin.finance.payment.exception;

import org.apache.logging.log4j.util.Strings;
import org.springframework.http.HttpStatus;

public class BusinessException extends ApplicationException {

    public BusinessException(String messageKey, Object... args) {
        super(messageKey, args, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public BusinessException(String messageKey) {
        super(messageKey, Strings.EMPTY_ARRAY, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
