package ir.tamin.finance.payment.service;

import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQuery;

import java.util.List;

public interface PaymentGroupDetailService {
    long deletePaymentsDetailByPaymentGroupId(Long paymentGroupId);

    long deletePaymentFromPaymentGroupDetail(Long paymentId, Long paymentGroupId);

    long deletePaymentFromPaymentDetailGroup(JPAQuery<Long> selectedPaymentIds, Long paymentGroupId);

    long insertPaymentsTOPaymentDetails(Long paymentGroupId, Integer bankId , List<Integer> durate ,  BooleanExpression booleanExpression);
}
