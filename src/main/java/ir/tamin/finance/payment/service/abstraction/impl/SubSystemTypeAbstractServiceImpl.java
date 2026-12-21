package ir.tamin.finance.payment.service.abstraction.impl;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.subsystemtype.SubSystemTypeGetAllResult;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.service.SubSystemTypeService;
import ir.tamin.finance.payment.service.abstraction.SubSystemTypeAbstractService;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public abstract class SubSystemTypeAbstractServiceImpl implements SubSystemTypeAbstractService {

    private final SubSystemTypeService subSystemTypeService;

    @Override
    public PagedResult<SubSystemTypeGetAllResult> find(PagedCommand pagedCommand) {
        return subSystemTypeService.findActive(getSystemType(), pagedCommand);
    }

    public abstract SystemTypeEnum getSystemType();
}
