package ir.tamin.finance.payment.mapper;

import ir.tamin.finance.payment.dto.sign.setting.SignSettingCreateCommand;
import ir.tamin.finance.payment.dto.sign.setting.SignSettingResult;
import ir.tamin.finance.payment.entity.SignSettingEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SignSettingMapper {

    SignSettingResult toResult(SignSettingEntity signSettingEntity);

    SignSettingEntity toEntity(SignSettingCreateCommand signSettingCreateCommand);
}
