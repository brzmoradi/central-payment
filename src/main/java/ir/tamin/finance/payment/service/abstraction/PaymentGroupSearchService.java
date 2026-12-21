package ir.tamin.finance.payment.service.abstraction;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupResult;

public interface PaymentGroupSearchService {

    PagedResult<PaymentGroupResult> search(PagedCommand pagedCommand);
}
