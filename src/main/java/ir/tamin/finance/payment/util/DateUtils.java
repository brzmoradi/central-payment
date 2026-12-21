package ir.tamin.finance.payment.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.List;

public class DateUtils {
    public static final
    DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ISO_DATE;


    public static final String PERSIAN_DATE_FORMAT_VALIDATE = "(\\d{4})(\\d{2})(\\d{2})";


    public static final List<DateTimeFormatter> LOCAL_DATE_TIME_FORMATTERS =
            Arrays.asList(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"), // فرمت کامل
                    DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss")// فرمت با اسلش
            );

    public static LocalDateTime parseLocalDateTime(String value) {
        for (DateTimeFormatter formatter : LOCAL_DATE_TIME_FORMATTERS) {
            try {
                return LocalDateTime.parse(value, formatter);
            } catch (DateTimeParseException ex) {
            }
        }
        throw new IllegalArgumentException("Invalid date format: " + value);
    }


    public static String FormatedPersianDate(Integer persianDate) {
        if (persianDate == null) return null;
        return FormatedPersianDate(persianDate.toString());
    }


    public static String FormatedPersianDate(String persianDate) {
        if (persianDate == null) {
            return null;
        }
        return persianDate.replaceAll(PERSIAN_DATE_FORMAT_VALIDATE, "$1/$2/$3");
    }
}

