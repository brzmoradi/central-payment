package ir.tamin.finance.payment.rest.mapper;

import ir.tamin.finance.payment.dto.sign.setting.SignSettingCreateCommand;
import ir.tamin.finance.payment.dto.sign.setting.SignSettingUpdateCommand;
import ir.tamin.finance.payment.rest.dto.sign.setting.SignSettingCreateRequest;
import ir.tamin.finance.payment.rest.dto.sign.setting.SignSettingUpdateRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SignSettingRestMapper {
    SignSettingCreateCommand toCreateCommand(SignSettingCreateRequest signSettingCreateRequest);

    SignSettingUpdateCommand toUpdateCommand(SignSettingUpdateRequest signSettingUpdateRequest);
}
