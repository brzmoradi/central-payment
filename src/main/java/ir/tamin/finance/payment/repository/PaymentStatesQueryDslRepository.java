package ir.tamin.finance.payment.repository;

import com.querydsl.jpa.impl.JPAQuery;
import ir.tamin.finance.payment.enums.PaymentStatus;

public interface PaymentStatesQueryDslRepository {
    long setStatesFromRejectedPayment(JPAQuery<Long> selectedPaymentIds, PaymentStatus paymentStatus, String createdBy , String description);
}
