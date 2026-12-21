package ir.tamin.finance.payment.exception;

import org.springframework.http.HttpStatus;

import static ir.tamin.finance.payment.exception.ExceptionKeyMessages.BRANCH_STATUS_NOT_SUPPORTED_EXCEPTION;

public class BranchStatusNotSupportedException extends ApplicationException {

    public BranchStatusNotSupportedException(Object... args) {
        super(BRANCH_STATUS_NOT_SUPPORTED_EXCEPTION, args, HttpStatus.BAD_REQUEST);
    }
}
