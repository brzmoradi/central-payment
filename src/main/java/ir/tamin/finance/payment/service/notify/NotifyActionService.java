package ir.tamin.finance.payment.service.notify;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.notify.CreateNotifyActionCommand;
import ir.tamin.finance.payment.dto.notify.NotifyActionResult;
import ir.tamin.finance.payment.dto.notify.UpdateLastCursorIdCommand;
import ir.tamin.finance.payment.enums.SystemTypeEnum;

public interface NotifyActionService {

    NotifyActionResult createNotifyAction(CreateNotifyActionCommand createNotifyActionCommand);

    PagedResult<NotifyActionResult> findAll(SystemTypeEnum systemType, PagedCommand pagedCommand);

    NotifyActionResult updateLastCursorId(Long id, UpdateLastCursorIdCommand updateLastCursorIdCommand);

}
