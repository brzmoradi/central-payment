package ir.tamin.finance.payment.service.abstraction.impl;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.notify.NotifyActionResult;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.service.abstraction.NotifyActionAbstractService;
import ir.tamin.finance.payment.service.notify.NotifyActionService;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public abstract class NotifyActionAbstractServiceImpl implements NotifyActionAbstractService {
    private final NotifyActionService notifyActionService;

    @Override
    public PagedResult<NotifyActionResult> findAll(PagedCommand pagedCommand) {
        return notifyActionService.findAll(getSystemType(), pagedCommand);
    }
    public abstract SystemTypeEnum getSystemType();

}
