package ir.tamin.finance.payment.annotation.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Constraint(validatedBy = FieldValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface FieldValidation {
    boolean notNull() default false;
    boolean notBlank() default false;
    int stringMin() default 0;
    int stringMax() default 10000;
    boolean stringSize() default false;
    boolean customRegex() default false;
    String customRegexPattern() default "^[ئءيآابپتثجچحخدذرزژسشصضطظعغفقکگكلمنوهی /1234567890()A-Za-z،_-]+$";

    boolean digitOnly() default false;

    long digitSizeMin() default 0;
    long digitSizeMax() default Long.MAX_VALUE;
    boolean digitSize() default false;

    boolean checkDate() default false;
    
    String message() default "field.is.invalid";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
