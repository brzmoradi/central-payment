package ir.tamin.finance.payment.rest.mapper;

import ir.tamin.finance.payment.dto.systemtype.SystemTypeCreationCommand;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeUpdateCommand;
import ir.tamin.finance.payment.rest.dto.systemtype.SystemTypeCreationRequest;
import ir.tamin.finance.payment.rest.dto.systemtype.SystemTypeUpdateRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SystemTypeRestMapper {
    SystemTypeCreationCommand toCreationSystemTypeCommand(SystemTypeCreationRequest systemTypeCreationRequest);

    SystemTypeUpdateCommand toSystemTypeUpdateCommand(SystemTypeUpdateRequest systemTypeUpdateRequest);

}
