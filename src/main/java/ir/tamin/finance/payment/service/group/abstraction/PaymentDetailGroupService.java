package ir.tamin.finance.payment.service.group.abstraction;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.payment.PaymentResult;
import ir.tamin.finance.payment.enums.SystemTypeEnum;

public interface PaymentDetailGroupService<R extends PaymentResult> {

    PagedResult<R> getList(
            Long paymentGroupId, PagedCommand pagedCommand
    );

    SystemTypeEnum getSystemType();
}
