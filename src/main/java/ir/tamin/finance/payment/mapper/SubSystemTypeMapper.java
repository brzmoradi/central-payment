package ir.tamin.finance.payment.mapper;

import ir.tamin.finance.payment.dto.subsystemtype.*;
import ir.tamin.finance.payment.entity.SubSystemTypeEntity;
import ir.tamin.finance.payment.entity.SystemTypeEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SubSystemTypeMapper {
    @Mapping(source = "systemType.id", target = " systemTypeId")
    SubSystemTypeResult toResult(SubSystemTypeEntity subSystemType);

    @Mapping(source = "id", target = "subSystemTypeId")
    SubSystemTypeCreationResult toSubSystemTypeCreationResult(SubSystemTypeEntity subSystemType);

    @Mapping(source = "cmd.code", target = "code")
    @Mapping(source = "cmd.title", target = "title")
    @Mapping(source = "cmd.titleEn", target = "titleEn")
    @Mapping(source = "cmd.description", target = "description")
    @Mapping(source = "systemType", target = "systemType")
    @Mapping(target = "id", ignore = true)
    SubSystemTypeEntity toEntity(SubSystemTypeCreationCommand cmd, SystemTypeEntity systemType);


    @Mapping(source = "systemTypeId", target = "systemType.id")
    SubSystemTypeEntity toEntity(SubSystemTypeCreationCommand subSystemTypeCreationCommand);

    SubSystemTypeEntity toEntity(SubSystemTypeResult subSystemTypeResult);

    @Mapping(target = "systemTypeId", source = "systemType.id")
    SubSystemTypeGetAllResult toSubSystemTypeGetAllResult(SubSystemTypeEntity subsystemType);
}
