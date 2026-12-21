package ir.tamin.finance.payment.util;

import com.ibm.icu.text.SimpleDateFormat;
import com.ibm.icu.util.Calendar;
import com.ibm.icu.util.ULocale;
import ir.tamin.finance.payment.dto.date.LocalPersianDateDTO;
import ir.tamin.finance.payment.exception.BadRequestException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

import static ir.tamin.finance.payment.exception.ExceptionKeyMessages.PAYMENTS_REFERENCE_IDS_INVALID_EXCEPTION;

public class PersianDateUtils {

    public static final String PERSIAN_DATE_REGEX =
            "^(?:13|14)\\d{2}(?:(?:0[1-6](?:0[1-9]|[12]\\d|3[01]))|(?:0[7-9]|1[0-2])(?:0[1-9]|[12]\\d|30))$";

    public static final String PERSIAN_MONTH_DATE_REGEX =
            "^(?:13|14)\\d{2}(?:0[1-9]|1[0-2])$";

    private static final String PATTERN = "yyyyMMdd";
    private static final String MONTH_PATTERN = "yyyyMM";
    private static final ULocale PERSIAN_LOCALE = new ULocale("fa_IR@calendar=persian");
    private static final ULocale EN_IR_LOCALE = new ULocale("EN_IR");

    public static Integer convertToShamsi(LocalDateTime ldt) {
        Date date = Date.from(ldt.atZone(ZoneId.systemDefault()).toInstant());
        Calendar persianCal = Calendar.getInstance(PERSIAN_LOCALE);
        persianCal.setTime(date);
        SimpleDateFormat sdf = new SimpleDateFormat(PATTERN, EN_IR_LOCALE);
        sdf.setCalendar(persianCal);
        return Integer.valueOf(sdf.format(date));
    }

    public static String convertToFormattedDate(Long date) {
        if (date == null || date.toString().length() != 8) {
            throw new BadRequestException(PAYMENTS_REFERENCE_IDS_INVALID_EXCEPTION);
        }
        var dateStr = String.format("%08d", date);

        return dateStr.substring(0, 4) + "/" +
                dateStr.substring(4, 6) + "/" +
                dateStr.substring(6, 8);
    }

    public static String convertToShamsi(LocalDate localDate) {
        var date = Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
        var persianCal = Calendar.getInstance(PERSIAN_LOCALE);
        persianCal.setTime(date);

        var year = persianCal.get(Calendar.YEAR);
        var month = persianCal.get(Calendar.MONTH) + 1;
        var day = persianCal.get(Calendar.DAY_OF_MONTH);

        return year + "/" + month + "/" + day;
    }

    public static LocalPersianDateDTO convertToLocalPersianDate(LocalDate localDate) {
        var date = Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
        var persianCal = Calendar.getInstance(PERSIAN_LOCALE);
        persianCal.setTime(date);
        return new LocalPersianDateDTO(
                persianCal.get(Calendar.YEAR),
                persianCal.get(Calendar.MONTH) + 1,
                persianCal.get(Calendar.DAY_OF_MONTH)
        );
    }


    public static LocalDateTime convertFromShamsi(Integer shamsiDate) {
        if (shamsiDate == null) return null;
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(PATTERN, EN_IR_LOCALE);
            Calendar persianCal = Calendar.getInstance(PERSIAN_LOCALE);
            sdf.setCalendar(persianCal);
            Date date = sdf.parse(shamsiDate.toString());
            return LocalDateTime.ofInstant(
                    date.toInstant(),
                    ZoneId.systemDefault()
            );
        } catch (Exception e) {
            return null;
        }

    }

    public static String convertToShamsiMonth(LocalDateTime ldt) {
        if (ldt == null) {
            return null;
        }
        Date date = Date.from(ldt.atZone(ZoneId.systemDefault()).toInstant());
        Calendar persianCal = Calendar.getInstance(PERSIAN_LOCALE);
        persianCal.setTime(date);
        SimpleDateFormat sdf = new SimpleDateFormat(MONTH_PATTERN, EN_IR_LOCALE);
        sdf.setCalendar(persianCal);
        return sdf.format(date);
    }

    public static LocalDateTime convertFromShamsiMonth(String shamsiMonth) {
        if (shamsiMonth == null) {
            return null;
        }
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(MONTH_PATTERN, EN_IR_LOCALE);
            Calendar persianCal = Calendar.getInstance(PERSIAN_LOCALE);
            sdf.setCalendar(persianCal);

            // Parse the string to a Date object
            Date date = sdf.parse(shamsiMonth);

            // Convert Date to LocalDateTime
            return LocalDateTime.ofInstant(
                    date.toInstant(),
                    ZoneId.systemDefault()
            );
        } catch (Exception e) {
            return null;
        }
    }

    public static void main(String[] args) {
        System.out.println(convertToShamsiMonth(LocalDateTime.now()));
        System.out.println(convertFromShamsiMonth("140412"));
    }
}
