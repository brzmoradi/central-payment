package ir.tamin.finance.payment.rest.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.dto.sign.setting.SignSettingCreateCommand;
import ir.tamin.finance.payment.dto.sign.setting.SignSettingResult;
import ir.tamin.finance.payment.dto.sign.setting.SignSettingUpdateCommand;
import ir.tamin.finance.payment.rest.dto.sign.setting.SignSettingCreateRequest;
import ir.tamin.finance.payment.rest.dto.sign.setting.SignSettingUpdateRequest;
import ir.tamin.finance.payment.rest.mapper.SignSettingRestMapper;
import ir.tamin.finance.payment.service.SignSettingService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static ir.tamin.finance.payment.constant.Messages.SIGN_SETTING_CREATION_SUCCESSFULLY_MESSAGE;

@RestController
@RequestMapping(value = "/${central-payment.version}/signer-settings")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class SignSettingController {

    private final SignSettingService signSettingService;
    private final SignSettingRestMapper signSettingRestMapper;
    private final MessageResourceHelper messageResourceHelper;

    @PostMapping
    public ApiResponse<SignSettingResult> create(@RequestBody @Valid SignSettingCreateRequest signSettingCreateRequest) {
        SignSettingCreateCommand command = signSettingRestMapper.toCreateCommand(signSettingCreateRequest);
        SignSettingResult result = signSettingService.createSignSetting(command);
        return ApiResponse.created(result, messageResourceHelper.getMessage(SIGN_SETTING_CREATION_SUCCESSFULLY_MESSAGE));
    }

    @PutMapping("/{id}")
    public ApiResponse<SignSettingResult> update(@PathVariable Integer id, @RequestBody @Valid SignSettingUpdateRequest signSettingUpdateRequest) {
        SignSettingUpdateCommand updateCommand = signSettingRestMapper.toUpdateCommand(signSettingUpdateRequest);
        SignSettingResult result = signSettingService.updateSignSetting(id, updateCommand);
        return ApiResponse.ok(result);
    }

    @GetMapping("/{id}")
    public ApiResponse<SignSettingResult> getById(@PathVariable Integer id) {
        SignSettingResult signSettingResult = signSettingService.getSignSettingById(id);
        return ApiResponse.ok(signSettingResult);
    }

    @GetMapping("/system-type/{id}")
    public ApiResponse<List<SignSettingResult>> getBySystemTypeId(@PathVariable Integer id) {
        List<SignSettingResult> signSettingResults = signSettingService.getSignSettingBySystemTypeId(id);
        return ApiResponse.ok(signSettingResults);
    }

}
