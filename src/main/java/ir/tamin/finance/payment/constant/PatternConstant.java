package ir.tamin.finance.payment.constant;

public class PatternConstant {

    public static final String PATTERN_PERSIAN_DATE_FORMAT = "yyyyMMdd";
    public static final String PATTERN_PERSIAN_DATE_REGEX = "^1\\d{3}[0-3][0-9]\\d{2}$";


    public static String matcher(String input) {
        if (input.matches(PATTERN_PERSIAN_DATE_REGEX)) {
            return input;
        }
        return null;
    }

}
