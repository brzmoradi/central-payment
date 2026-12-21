package ir.tamin.finance.payment.mapper.group.abstraction;

import ir.tamin.finance.payment.dto.payment.PaymentResult;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import org.mapstruct.Mapping;

public interface PaymentResultMapper<E extends PaymentEntity, R extends PaymentResult> {

    @Mapping(target = "paymentGroupId", source = "groupDetail.paymentGroup.id")
    R toResult(E paymentEntity);

    SystemTypeEnum getSystemType();

    Class<E> getEntityType();

    Class<R> getResultType();

}
