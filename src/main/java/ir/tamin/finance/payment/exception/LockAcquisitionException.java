package ir.tamin.finance.payment.exception;

import org.apache.logging.log4j.util.Strings;
import org.springframework.http.HttpStatus;

public class LockAcquisitionException extends ApplicationException {

    public LockAcquisitionException(String messageKey, Object... args) {
        super(messageKey, args, HttpStatus.CONFLICT);
    }

    public LockAcquisitionException(String messageKey) {
        super(messageKey, Strings.EMPTY_ARRAY, HttpStatus.CONFLICT);
    }
}
