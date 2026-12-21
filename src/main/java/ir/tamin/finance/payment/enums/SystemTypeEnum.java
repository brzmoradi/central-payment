package ir.tamin.finance.payment.enums;

import lombok.Getter;

@Getter
public enum SystemTypeEnum {
    PENSION("مستمری"),
    SHORT_TERM("کوتاه مدت"),
    RASA("اسناد پزشکی"),
    REFUND("استرداد حق بیمه"),
    CUSTOMER_CLUB("باشگاه مشتریان"),
    PAYROLL("حقوق و دستمزد");

    private final String persianName;

    SystemTypeEnum(String persianName) {
        this.persianName = persianName;
    }
}
