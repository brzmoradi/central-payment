package ir.tamin.finance.payment.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringUtils {

    private final static Pattern FIELD_PROPERTY_PATTERN = Pattern.compile("'([^']+)'");

    public static final String STRING_DESCRIPTION_REGEX_PATTERN = "^[ئءيآابپتثجچحخدذرزژسشصضطظعغفقکگكلمنوهی /1234567890()A-Za-z،_-]+$";

    private StringUtils() {
    }


    public static String getFieldPathProperty(String fieldDetailMessage) {
        if (org.apache.commons.lang3.StringUtils.isEmpty(fieldDetailMessage)) {
            return "";
        }

        Matcher matcher = FIELD_PROPERTY_PATTERN.matcher(fieldDetailMessage);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return "";
    }

}
