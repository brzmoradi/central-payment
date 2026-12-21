package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.subsystemtype.SubSystemTypeCreationCommand;
import ir.tamin.finance.payment.dto.subsystemtype.SubSystemTypeCreationResult;
import ir.tamin.finance.payment.dto.subsystemtype.SubSystemTypeGetAllResult;
import ir.tamin.finance.payment.dto.subsystemtype.SubSystemTypeResult;
import ir.tamin.finance.payment.dto.subsystemtype.SubSystemTypeUpdateCommand;
import ir.tamin.finance.payment.dto.subsystemtype.SubSystemTypeUpdateResult;
import ir.tamin.finance.payment.entity.SubSystemTypeEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;

import java.util.Collection;
import java.util.List;

public interface SubSystemTypeService {
    SubSystemTypeCreationResult createSubSystemType(SubSystemTypeCreationCommand subSystemTypeCreationCommand);

    void deleteSubSystemTypeById(Integer id);

    SubSystemTypeUpdateResult updateSubSystemType(SubSystemTypeUpdateCommand subSystemTypeUpdateCommand);

    PagedResult<SubSystemTypeGetAllResult> search(PagedCommand command);

    PagedResult<SubSystemTypeGetAllResult> findActive(SystemTypeEnum systemType, PagedCommand pagedCommand);

    SubSystemTypeResult getSubSystemTypeById(Integer id);

    List<SubSystemTypeResult> getByIds(Collection<Integer> ids);

    SubSystemTypeResult getSubSystemTypeByCode(String code);

    SubSystemTypeEntity getSubSystemTypeEntityByCode(String code);
}
