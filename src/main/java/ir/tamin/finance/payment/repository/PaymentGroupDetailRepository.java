package ir.tamin.finance.payment.repository;

import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQuery;

import java.util.List;

public interface PaymentGroupDetailRepository {
    long deleteByPaymentGroupId(Long paymentGroupId);

    long deletePaymentFromPaymentDetailGroup(Long paymentId, Long paymentGroupId);

    long deletePaymentFromPaymentDetailGroup(JPAQuery<Long> selectedPaymentIds, Long paymentGroupId);

    long insertPaymentsTOPaymentDetails(Long paymentGroupId, Integer bankId, List<Integer> durate, BooleanExpression booleanExpression);
}
