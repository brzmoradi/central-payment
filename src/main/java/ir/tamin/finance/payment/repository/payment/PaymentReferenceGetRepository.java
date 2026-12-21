package ir.tamin.finance.payment.repository.payment;

import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;

import java.util.Optional;

public interface PaymentReferenceGetRepository<E extends PaymentEntity> {

    Optional<E> getByReferenceIdAndSystemTypeId(String referenceId, Integer systemTypeId, SystemTypeEnum systemType);

}
