package ir.tamin.finance.payment.service.abstraction;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.notify.NotifyActionResult;

public interface NotifyActionAbstractService {
    PagedResult<NotifyActionResult> findAll(PagedCommand pagedCommand);
}
