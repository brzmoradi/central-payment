package ir.tamin.finance.payment.constant;

import lombok.NoArgsConstructor;

@NoArgsConstructor(access = lombok.AccessLevel.PRIVATE)
public class MessageTopics {

    public static final String CUSTOMER_CLUB_PAYMENT = "customer-club-payment";
    public static final String CLUB_PAYMENT_REPLY = "club-payment_reply";

    public static final String SALARY_PAYMENT = "salary-payment";
    public static final String SALARY_PAYMENT_REPLY = "salary-payment_reply";

    public static final String PENSION_PAYMENT = "pension-payment";
}
