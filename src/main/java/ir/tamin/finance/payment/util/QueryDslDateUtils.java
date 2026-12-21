package ir.tamin.finance.payment.util;

import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.core.types.dsl.NumberExpression;
import com.querydsl.core.types.dsl.StringExpression;

public class QueryDslDateUtils {

    public static StringExpression formatPersianDate(NumberExpression<Long> dateNumberExpression) {
        // ابتدا به صورت امن به String تبدیل می‌کنیم
        StringExpression dateStr = dateNumberExpression.stringValue();

        // حالا تکه‌ها رو جدا کرده و به هم می‌چسبانیم
        return dateStr.substring(0, 4)   // سال (از ایندکس 0 تا 4)
                .concat("/")
                .concat(dateStr.substring(4, 6)) // ماه
                .concat("/")
                .concat(dateStr.substring(6, 8)); // روز
    }


    public static Expression<String> toPersianDate(Expression<?> dateExpression) {
        return Expressions.stringTemplate(
                "TO_CHAR({0}, 'YYYY/MM/DD', 'NLS_CALENDAR=''Persian''')",
                dateExpression
        );
    }
}
