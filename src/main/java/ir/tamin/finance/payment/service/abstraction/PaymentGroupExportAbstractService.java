package ir.tamin.finance.payment.service.abstraction;

import ir.tamin.finance.payment.dto.payment.group.PaymentGroupResult;
import ir.tamin.finance.payment.enums.FileTypeEnum;

public interface PaymentGroupExportAbstractService {
    void exportAllSupportedFiles(PaymentGroupResult paymentGroup, FileTypeEnum exportFileStrategy);
}
