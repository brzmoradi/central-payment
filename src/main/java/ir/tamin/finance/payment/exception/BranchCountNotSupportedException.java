package ir.tamin.finance.payment.exception;

import org.springframework.http.HttpStatus;

import static ir.tamin.finance.payment.exception.ExceptionKeyMessages.BRANCH_COUNT_NOT_SUPPORTED_EXCEPTION;

public class BranchCountNotSupportedException extends ApplicationException {
    public BranchCountNotSupportedException() {
        super(BRANCH_COUNT_NOT_SUPPORTED_EXCEPTION, null, HttpStatus.BAD_REQUEST);
    }
}
