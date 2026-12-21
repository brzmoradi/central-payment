package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.dto.sign.setting.SignSettingCreateCommand;
import ir.tamin.finance.payment.dto.sign.setting.SignSettingResult;
import ir.tamin.finance.payment.dto.sign.setting.SignSettingUpdateCommand;

import java.util.List;

public interface SignSettingService {
    SignSettingResult createSignSetting(SignSettingCreateCommand signSettingCreateCommand);
    SignSettingResult updateSignSetting(Integer id , SignSettingUpdateCommand signSettingCreateCommand);
    SignSettingResult getSignSettingById(Integer id);
    List<SignSettingResult> getSignSettingBySystemTypeId(Integer systemTypeId);
}
