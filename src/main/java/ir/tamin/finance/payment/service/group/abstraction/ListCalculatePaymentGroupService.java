package ir.tamin.finance.payment.service.group.abstraction;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.createlist.PaymentGroupCreateCommand;
import ir.tamin.finance.payment.dto.payment.PaymentResult;
import ir.tamin.finance.payment.enums.SystemTypeEnum;

public interface ListCalculatePaymentGroupService<C extends PaymentGroupCreateCommand> {

    PagedResult<? extends PaymentResult> getList(
            C command,
            Integer systemTypeId,
            PagedCommand pagedCommand
    );

    SystemTypeEnum getSystemType();

}
