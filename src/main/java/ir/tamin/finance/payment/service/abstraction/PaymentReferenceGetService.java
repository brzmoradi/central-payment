package ir.tamin.finance.payment.service.abstraction;

import ir.tamin.finance.payment.enums.SystemTypeEnum;

public interface PaymentReferenceGetService<R> {

    R getByReferenceIdAndSystemTypeCode(String referenceId, String systemCode);

    SystemTypeEnum getSystemType();
}
