package ir.tamin.finance.payment.service;

import com.querydsl.jpa.impl.JPAQuery;
import ir.tamin.finance.payment.dto.payment.PaymentResult;
import ir.tamin.finance.payment.enums.PaymentStatus;

public interface RemovePaymentService {
    PaymentResult removePaymentFromPaymentGroupWithCalculateFromInit(Long paymentId, Long paymentGroupId);

    PaymentResult removePaymentFromPaymentGroupWithCalculate(Long paymentId, Long paymentGroupId, PaymentStatus paymentStatus);

    PaymentResult removePaymentFromPaymentGroup(Long paymentId, Long paymentGroupId, PaymentStatus paymentStatus, boolean deletedRelation);

    long removePaymentFromPaymentGroup(JPAQuery<Long> selectedPaymentIds, Long paymentGroupId, PaymentStatus paymentStatus, boolean deletedRelation);

    PaymentResult changePaymentState(Long paymentId, PaymentStatus paymentStatus);
}
