package ir.tamin.finance.payment.service.abstraction;

import ir.tamin.finance.payment.enums.FileTypeEnum;

public interface GenerateFilePaymentGroupAbstractService {

    void control(Long paymentGroupId, FileTypeEnum exportFileStrategy);

    void payment(Long paymentGroupId, FileTypeEnum exportFileStrategy);
}
