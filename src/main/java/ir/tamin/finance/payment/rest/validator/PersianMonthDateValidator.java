package ir.tamin.finance.payment.rest.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PersianMonthDateValidator implements ConstraintValidator<ValidPersianMonthDate, Integer> {
    private boolean nullable;

    @Override
    public void initialize(ValidPersianMonthDate constraintAnnotation) {
        this.nullable = constraintAnnotation.nullable();
    }

    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext context) {
        if (value == null) return nullable;
        int length = String.valueOf(value).length();
        return length == 6;
    }
}
