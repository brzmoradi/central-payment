package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.systemtype.paymentmode.SystemTypePaymentModeCreationCommand;
import ir.tamin.finance.payment.dto.systemtype.paymentmode.SystemTypePaymentModeResult;
import ir.tamin.finance.payment.enums.PaymentMode;
import ir.tamin.finance.payment.enums.SystemTypeEnum;

public interface SystemTypePaymentModeService {

    SystemTypePaymentModeResult create(SystemTypePaymentModeCreationCommand command);

    SystemTypePaymentModeResult getById(Integer id);

    PagedResult<SystemTypePaymentModeResult> getBySystemTypeId(Integer systemTypeId);

    PagedResult<SystemTypePaymentModeResult> getBySystemType(SystemTypeEnum systemType);

    SystemTypePaymentModeResult checkAndGet(Integer systemTypeId, PaymentMode paymentMode);

    PagedResult<SystemTypePaymentModeResult> search(PagedCommand pagedCommand);


    SystemTypePaymentModeResult toggleActive(Integer id);

}
