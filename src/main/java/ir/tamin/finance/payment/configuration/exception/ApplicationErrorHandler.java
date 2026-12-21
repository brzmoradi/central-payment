package ir.tamin.finance.payment.configuration.exception;

import ir.tamin.finance.payment.domain.BaseResponse;
import ir.tamin.finance.payment.exception.ApplicationException;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import ir.tamin.finance.payment.util.StringUtils;
import ir.tamin.springframework.logging.logger.AppLogger;
import ir.tamin.springframework.security.exception.ForbiddenAccessException;
import ir.tamin.springframework.security.exception.UnauthorizedException;
import jakarta.validation.ConstraintDeclarationException;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.hibernate.exception.ConstraintViolationException;
import org.hibernate.query.sqm.PathElementException;
import org.springframework.context.NoSuchMessageException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.mapping.PropertyReferenceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.sql.SQLException;
import java.util.Objects;

import static ir.tamin.finance.payment.exception.ExceptionKeyMessages.*;

@ControllerAdvice
@RequiredArgsConstructor
public class ApplicationErrorHandler {

    private final AppLogger appLogger;
    private final MessageResourceHelper messageResourceHelper;

    @ExceptionHandler(ConstraintDeclarationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleConstraintDeclarationException(ConstraintDeclarationException ex) {
        return ErrorResponse.builder()
                .status(HttpStatus.BAD_REQUEST.value())
                .data(ex.getMessage())
                .build();
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<BaseResponse<Void>> handleUnauthorizedException(UnauthorizedException ex) {
        appLogger.errorLog(ExceptionLog.builder().message(ex.getMessage()).build(), "UNAUTHORIZED_EXCEPTION");

        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(new BaseResponse<>(HttpStatus.UNAUTHORIZED.value(), BaseResponse.FamilyType.CLIENT_ERROR, ex.getMessage()));
    }

    @ExceptionHandler(ForbiddenAccessException.class)
    public ResponseEntity<BaseResponse<Void>> handleForbiddenAccessException(ForbiddenAccessException ex) {
        appLogger.errorLog(ExceptionLog.builder().message(ex.getMessage()).build(), "FORBIDDEN_ACCESS_EXCEPTION");
        return ResponseEntity
                .status(HttpStatus.FORBIDDEN)
                .body(new BaseResponse<>(HttpStatus.FORBIDDEN.value(), BaseResponse.FamilyType.ERROR, ex.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<BaseResponse<Void>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        String localizedMessage = ex.getBindingResult().getAllErrors().stream()
                .map(this::resolveMessage)
                .filter(Objects::nonNull)
                .findFirst()
                .orElseGet(() -> messageResourceHelper.getMessage(METHOD_ARGUMENT_INVALID_EXCEPTION_DEFAULT_MESSAGE));

        appLogger.errorLog(ExceptionLog.builder().message(localizedMessage).build(), "METHOD_ARGUMENT_EXCEPTION");

        return ResponseEntity
                .status(ex.getStatusCode())
                .body(new BaseResponse<>(ex.getStatusCode().value(), BaseResponse.FamilyType.ERROR, localizedMessage));
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<BaseResponse<Void>> handleMissingServletRequestParameterException(MissingServletRequestParameterException ex) {
        var localizedMessage = messageResourceHelper.getMessage(REQUEST_PARAM_INVALID_EXCEPTION_MESSAGE, ex.getParameterName());
        appLogger.errorLog(ExceptionLog.builder().message(localizedMessage).build(), "MISSING_REQUEST_PARAM_EXCEPTION");

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new BaseResponse<>(HttpStatus.BAD_REQUEST.value(), BaseResponse.FamilyType.ERROR, localizedMessage));
    }

    @ExceptionHandler(value = org.hibernate.query.sqm.PathElementException.class)
    public ResponseEntity<BaseResponse<Void>> handlePathElementException(PathElementException ex) {
        var localizedMessage = messageResourceHelper.getMessage(INVALID_FILTER_PARAMETER_INSERTED, StringUtils.getFieldPathProperty(ex.getMessage()));
        appLogger.errorLog(ExceptionLog.builder().message(localizedMessage).build(), INVALID_FILTER_PARAMETER_INSERTED);

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new BaseResponse<>(HttpStatus.BAD_REQUEST.value(), BaseResponse.FamilyType.ERROR, localizedMessage));
    }

    @ExceptionHandler(PropertyReferenceException.class)
    public ResponseEntity<BaseResponse<Void>> handlePathElementException(PropertyReferenceException ex) {
        var localizedMessage = messageResourceHelper.getMessage(INVALID_SORT_PARAMETER_INSERTED, StringUtils.getFieldPathProperty(ex.getMessage()));
        appLogger.errorLog(ExceptionLog.builder().message(localizedMessage).build(), INVALID_SORT_PARAMETER_INSERTED);

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new BaseResponse<>(HttpStatus.BAD_REQUEST.value(), BaseResponse.FamilyType.ERROR, localizedMessage));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<BaseResponse<Void>> handleDataIntegrityViolationExceptions(DataIntegrityViolationException ex) {
        String messageKey = getMessageKey(ex);
        String localizedMessage = messageResourceHelper.getMessage(messageKey);
        appLogger.errorLog(ExceptionLog.builder().message(localizedMessage).build(), "DATA_INTEGRITY_EXCEPTION");

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new BaseResponse<>(HttpStatus.BAD_REQUEST.value(), BaseResponse.FamilyType.ERROR, localizedMessage));
    }

    @ExceptionHandler(ApplicationException.class)
    public ResponseEntity<BaseResponse<Void>> handleApplicationException(ApplicationException ex) {
        String localizedMessage = messageResourceHelper.getMessage(ex.getMessageKey(), ex.getArgs());
        appLogger.errorLog(ExceptionLog.builder().message(localizedMessage).build(), "APPLICATION_EXCEPTION");

        return ResponseEntity
                .status(ex.getStatusCode())
                .body(new BaseResponse<>(ex.getStatusCode().value(), BaseResponse.FamilyType.ERROR, localizedMessage));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<BaseResponse<Void>> handleHttpMessageNotReadableException() {
        String localizedMessage = messageResourceHelper.getMessage(HTTP_MESSAGE_NOT_READABLE_EXCEPTION);
        appLogger.errorLog(ExceptionLog.builder().message(localizedMessage).build(), "HTTP_MESSAGE_NOT_READABLE_EXCEPTION");

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new BaseResponse<>(HttpStatus.BAD_REQUEST.value(), BaseResponse.FamilyType.ERROR, localizedMessage));
    }

    private String resolveMessage(ObjectError error) {
        try {
            return messageResourceHelper.getMessage(error.getDefaultMessage());
        } catch (NoSuchMessageException ignored) {
        }

        return null;
    }
    private String getMessageKey(DataIntegrityViolationException ex) {
        for (Throwable exception : ExceptionUtils.getThrowableList(ex)) {
            if (exception instanceof ConstraintViolationException cve) {
                String constraintName = cve.getConstraintName();
                if (constraintName != null && !constraintName.isBlank()) {
                    return constraintName.substring(constraintName.lastIndexOf('.') + 1);
                }
            }

            if (exception instanceof SQLException sqlEx) {
                String msg = sqlEx.getMessage();
                if (msg == null) continue;
                msg = msg.toLowerCase();

                if (msg.contains("cannot insert null")) {
                    return DATA_INTEGRITY_VIOLATION_NOT_NULL_EXCEPTION;
                }
            }
        }

        return DATA_INTEGRITY_VIOLATION_EXCEPTION;
    }
}
