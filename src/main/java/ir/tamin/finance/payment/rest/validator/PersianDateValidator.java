package ir.tamin.finance.payment.rest.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PersianDateValidator implements ConstraintValidator<ValidPersianDate, Integer> {
    private boolean nullable;

    @Override
    public void initialize(ValidPersianDate constraintAnnotation) {
        this.nullable = constraintAnnotation.nullable();
    }

    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext context) {
        if (value == null) return nullable;
        int length = String.valueOf(value).length();
        return length == 8;
    }
}
