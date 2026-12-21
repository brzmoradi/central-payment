package ir.tamin.finance.payment.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ReturnStatus {

    INIT(1, "ایجاد شده"),
    PROCESSING(2, "در حال پردازش"),
    SUCCESS(3, "موفقیت"),
    PARTIAL( 4 , "موفقیت جزئی"),
    FAILED(5, "شکست خورده");

    private final Integer value;
    private final String title;
}
