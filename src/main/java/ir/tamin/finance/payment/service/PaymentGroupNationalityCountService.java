package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.dto.NationalityPaymentGroupResult;
import ir.tamin.finance.payment.enums.FileTypeEnum;
import ir.tamin.finance.payment.enums.SystemTypeEnum;

public interface PaymentGroupNationalityCountService {
    NationalityPaymentGroupResult getCount(Long paymentGroupId, FileTypeEnum fileType, SystemTypeEnum systemType);
}
