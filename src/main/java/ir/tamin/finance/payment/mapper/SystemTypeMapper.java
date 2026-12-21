package ir.tamin.finance.payment.mapper;

import ir.tamin.finance.payment.dto.systemtype.SystemTypeCreationCommand;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeGetAllResult;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeResult;
import ir.tamin.finance.payment.entity.SystemTypeEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SystemTypeMapper {

    SystemTypeEntity toEntity(SystemTypeCreationCommand systemTypeCreationCommand);

    SystemTypeEntity toEntity(SystemTypeResult systemTypeResult);

    SystemTypeResult toResult(SystemTypeEntity systemTypeEntity);

    SystemTypeGetAllResult toSystemTypeGetAllResult(SystemTypeEntity systemType);
}
