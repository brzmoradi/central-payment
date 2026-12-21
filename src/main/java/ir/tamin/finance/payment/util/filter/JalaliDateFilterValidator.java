package ir.tamin.finance.payment.util.filter;

import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.framework.ws.rest.json.Filter;
import ir.tamin.framework.ws.rest.json.FilterWrapper;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.util.CollectionUtils;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class JalaliDateFilterValidator {

    private static final int DEFAULT_MAX_MONTH_DIFF = 2;

    public enum DateField {
        EFFECTIVE_DATE("effectivePersianDate", 8),
        PERIOD_DATE("periodPersianMonthDate", 6);

        public final String property;
        public final int length;

        DateField(String property, int length) {
            this.property = property;
            this.length = length;

        }
    }

    public static void validateFormat(String dateStr, DateField field) {
        if (dateStr == null || dateStr.length() != field.length || !dateStr.matches("\\d+")) {
            throw new BadRequestException(
                    String.format("فرمت تاریخ نامعتبر است: %s", dateStr)
            );
        }

        int year = Integer.parseInt(dateStr.substring(0, 4));
        int month = Integer.parseInt(dateStr.substring(4, 6));

        if (year < 1300 || year > 1500)
            throw new BadRequestException("سال شمسی نامعتبر می باشد: " + year);

        if (month < 1 || month > 12)
            throw new BadRequestException("ماه باید بین ۱ و ۱۲ باشد: " + month);

        if (field == DateField.EFFECTIVE_DATE) {
            int day = Integer.parseInt(dateStr.substring(6, 8));
            int maxDay = (month <= 6) ? 31 : 30;
            if (day < 1 || day > maxDay)
                throw new BadRequestException(
                        String.format("روز %d برای ماه %d معتبر نیست", day, month)
                );
        }
    }

    public static int monthDiff(String from, String to, DateField field) {
        validateFormat(from, field);
        validateFormat(to, field);

        int fromTotal = Integer.parseInt(from.substring(0, 4)) * 12 + Integer.parseInt(from.substring(4, 6));
        int toTotal = Integer.parseInt(to.substring(0, 4)) * 12 + Integer.parseInt(to.substring(4, 6));
        return Math.abs(toTotal - fromTotal);
    }

    public static void validateDateRangeInFilter(FilterWrapper filterWrapper, DateField field, int maxMonthDiff, boolean required) {

        if (required && (filterWrapper == null || CollectionUtils.isEmpty(filterWrapper.getFilters()))) {
            throw new BadRequestException("filter.will.not.be.empty");
        }

        if (filterWrapper == null || filterWrapper.isEmpty()) return;

        String fromDate = null, toDate = null, equalDate = null;

        for (Filter filter : filterWrapper.getFilters()) {
            if (!field.property.equals(filter.getProperty())) continue;

            Filter.Operator op = filter.getOperator();

            if (op == Filter.Operator.AFTER || op == Filter.Operator.GREATER_THAN_OR_EQUAL) {
                fromDate = filter.getValue();
                validateFormat(fromDate, field);
            } else if (op == Filter.Operator.BEFORE || op == Filter.Operator.LESS_THAN_OR_EQUAL) {
                toDate = filter.getValue();
                validateFormat(toDate, field);
            } else if (op == Filter.Operator.EQUAL || op == Filter.Operator._EQUAL) {
                validateFormat(filter.getValue(), field);
                equalDate = filter.getValue();
            }
        }

        if (required && fromDate == null && toDate == null && equalDate == null) {
            throw new BadRequestException(
                    String.format("فیلتر '%s' الزامی است", field.property)
            );
        }

        if (fromDate != null && toDate != null) {
            int diff = monthDiff(fromDate, toDate, field);
            if (diff > maxMonthDiff)
                throw new BadRequestException(
                        String.format("بازه نمی‌تواند بیشتر از %d ماه باشد", maxMonthDiff)
                );
        }
    }

    public static void ValidateDateRangeInFilter(FilterWrapper filterWrapper, DateField field) {
        validateDateRangeInFilter(filterWrapper, field, DEFAULT_MAX_MONTH_DIFF, false);
    }

    public static void ValidateDateRangeInRequireFilter(FilterWrapper filterWrapper, DateField field) {
        validateDateRangeInFilter(filterWrapper, field, DEFAULT_MAX_MONTH_DIFF, true);
    }
}
