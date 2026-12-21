package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeCreationCommand;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeCreationResult;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeGetAllResult;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeResult;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeUpdateCommand;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeUpdateResult;
import ir.tamin.finance.payment.entity.SystemTypeEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;

import java.util.Optional;

public interface SystemTypeService {

    SystemTypeCreationResult createSystemType(SystemTypeCreationCommand command);

    SystemTypeUpdateResult updateSystemType(SystemTypeUpdateCommand updateCommand);

    void deleteSystemTypeById(Integer id);

    PagedResult<SystemTypeGetAllResult> search(PagedCommand command);

    SystemTypeResult getSystemTypeByCode(String code);

    SystemTypeEntity getSystemTypeEntityByCode(String code);

    SystemTypeResult getSystemTypeById(Integer systemTypeId);

    SystemTypeResult getSystemTypeByType(SystemTypeEnum systemType);

    Optional<SystemTypeEnum> getSystemTypeFromPage(PagedCommand pagedCommand, String property);
}
