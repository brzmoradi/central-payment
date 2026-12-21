package ir.tamin.finance.payment.util;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class PersianDateConverter {

    public static Integer toMonthDate(Integer persianDate) {
        return persianDate == null ? null : persianDate / 100;
    }

    public static boolean isValidPersianDate(Integer persianDate) {
        if (persianDate == null) return false;
        else {
            int result = persianDate / 100_000_000;
            return result == 1;
        }
    }

}
