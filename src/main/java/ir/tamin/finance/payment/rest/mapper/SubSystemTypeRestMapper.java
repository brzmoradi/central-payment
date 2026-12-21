package ir.tamin.finance.payment.rest.mapper;

import ir.tamin.finance.payment.dto.subsystemtype.SubSystemTypeCreationCommand;
import ir.tamin.finance.payment.dto.subsystemtype.SubSystemTypeUpdateCommand;
import ir.tamin.finance.payment.rest.dto.subsystemtype.SubSystemTypeCreationRequest;
import ir.tamin.finance.payment.rest.dto.subsystemtype.SubSystemTypeUpdateRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SubSystemTypeRestMapper {

    SubSystemTypeCreationCommand toSubSystemTypeCreationCommand(SubSystemTypeCreationRequest request);

    SubSystemTypeUpdateCommand toSubSystemTypeUpdateCommand(SubSystemTypeUpdateRequest request);

}
