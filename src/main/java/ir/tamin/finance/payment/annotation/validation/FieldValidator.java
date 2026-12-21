package ir.tamin.finance.payment.annotation.validation;


import ir.tamin.finance.payment.util.MessageResourceHelper;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.regex.Pattern;

@Component
public class FieldValidator implements ConstraintValidator<FieldValidation, Object> {

    @Autowired
    private MessageResourceHelper baseService;

    private boolean notNull;
    private boolean notBlank;
    private boolean stringSize;
    private int stringMin;
    private int stringMax;
    private boolean customRegex;
    private String customRegexPattern;
    private boolean digitOnly;
    private long digitSizeMin;
    private long digitSizeMax;
    private boolean digitSize;
    private boolean checkDate;

    private static final String notNullMessage = "field.must.not.be.null";
    private static final String notBlankMessage = "field.must.not.be.blank";
    private static final String sizeMessage = "field.string.size.is.invalid";
    private static final String customRegexMessage = "field.regex.pattern.is.invalid";
    private static final String suspiciousMessage = "field.contains.suspicious.content";
    private static final String digitOnlyMessage = "field.string.must.be.digit";
    private static final String digitSizeMessage = "field.integer.size.is.invalid";
    private static final String checkDateMessage = "field.date.is.invalid";


    @Override
    public void initialize(FieldValidation constraint) {
        this.notNull = constraint.notNull();
        this.notBlank = constraint.notBlank();
        this.stringSize = constraint.stringSize();
        this.stringMin = constraint.stringMin();
        this.stringMax = constraint.stringMax();
        this.customRegex = constraint.customRegex();
        this.customRegexPattern = constraint.customRegexPattern();
        this.digitOnly = constraint.digitOnly();
        this.digitSizeMin = constraint.digitSizeMin();
        this.digitSizeMax = constraint.digitSizeMax();
        this.digitSize = constraint.digitSize();
        this.checkDate = constraint.checkDate();
    }

    @Override
    public boolean isValid(Object value, ConstraintValidatorContext context) {
        if (notNull && value == null) {
            return buildViolation(context, buildValidationMessage(notNullMessage));
        }

        if (notBlank && value instanceof String str && str.trim().isEmpty()) {
            return buildViolation(context, buildValidationMessage(notBlankMessage));
        }

        if (stringSize && value instanceof String str) {
            if (str.length() < stringMin || str.length() > stringMax) {
                return buildViolation(context, buildValidationMessage(sizeMessage));
            }
        }

        if (customRegex && !customRegexPattern.isBlank() && value instanceof String str && !str.trim().isEmpty()) {
            Pattern pattern = Pattern.compile(customRegexPattern);
            if (!pattern.matcher(str).matches()) {
                return buildViolation(context, buildValidationMessage(customRegexMessage));
            }
        } else if (!customRegex && !digitOnly && value instanceof String str && !str.trim().isEmpty()) {
            if (!Pattern.matches(customRegexPattern, str)) {
                return buildViolation(context, buildValidationMessage(suspiciousMessage));
            }
        }

        if (digitOnly && value instanceof String str && !str.trim().isEmpty()) {
            if (!str.matches("\\d+")) {
                return buildViolation(context, buildValidationMessage(digitOnlyMessage));
            }
        }

        if (digitSize) {
            long digitValue;
            if (value instanceof Long l) {
                digitValue = l;
            } else if (value instanceof Integer i) {
                digitValue = i.longValue();
            } else if (value == null) {
                return true;
            } else {
                return buildViolation(context, buildValidationMessage(digitSizeMessage));
            }

            if (digitValue < digitSizeMin || digitValue > digitSizeMax) {
                return buildViolation(context, buildValidationMessage(digitSizeMessage));
            }
        }

        if (checkDate && value instanceof Date dateVal) {
            Date epoch = new Date(0); // 1970-01-01 00:00:00 UTC
            if (dateVal.before(epoch)) {
                return buildViolation(context, buildValidationMessage(checkDateMessage));
            }
        }

        return true;
    }

    private boolean buildViolation(ConstraintValidatorContext context, String message) {
        context.disableDefaultConstraintViolation();
        context.buildConstraintViolationWithTemplate(message).addConstraintViolation();
        return false;
    }

    private String buildValidationMessage(String validationMessage) {
        return baseService.getMessage(validationMessage);
    }
}
