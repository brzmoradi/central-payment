package ir.tamin.finance.payment.repository.payment.group;

import com.querydsl.core.types.dsl.BooleanExpression;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;

public interface CreatePaymentGroupDetailRepository<E extends PaymentEntity> {
    long createList(SystemTypeEnum systemTypeEnum, Integer bankId, BooleanExpression predicated, Long paymentGroupId, String depositAccountNumber , boolean branchSelected);
}
