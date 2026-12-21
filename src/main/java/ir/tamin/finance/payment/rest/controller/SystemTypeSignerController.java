package ir.tamin.finance.payment.rest.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.dto.signer.SystemTypeSignerCreateCommand;
import ir.tamin.finance.payment.dto.signer.SystemTypeSignerResult;
import ir.tamin.finance.payment.dto.signer.SystemTypeSignerUpdateCommand;
import ir.tamin.finance.payment.rest.dto.sign.setting.SystemTypeSignerCreateRequest;
import ir.tamin.finance.payment.rest.dto.sign.setting.SystemTypeSignerUpdateRequest;
import ir.tamin.finance.payment.rest.mapper.SystemTypeSignerRestMapper;
import ir.tamin.finance.payment.service.SystemTypeSignerService;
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

import static ir.tamin.finance.payment.constant.Messages.SYSTEM_SIGN_SIGNER_CREATION_SUCCESSFULLY_MESSAGE;

@RestController
@RequestMapping("/${central-payment.version}/system-type/signers")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class SystemTypeSignerController {

    private final SystemTypeSignerService systemTypeSignerService;
    private final SystemTypeSignerRestMapper systemTypeSignerRestMapper;
    private final MessageResourceHelper messageResource;

    @GetMapping("/system-type/{systemTypeId}")
    public ApiResponse<SystemTypeSignerResult> getBySystemTypeId(@PathVariable Integer systemTypeId) {
        SystemTypeSignerResult systemTypeSignerResult = systemTypeSignerService.getSystemTypeSignerBySystemTypeId(systemTypeId);
        return ApiResponse.ok(systemTypeSignerResult);
    }

    @GetMapping("/{id}")
    public ApiResponse<SystemTypeSignerResult> getById(@PathVariable Integer id) {
        SystemTypeSignerResult systemTypeSignerResult = systemTypeSignerService.getSystemTypeSignerById(id);
        return ApiResponse.ok(systemTypeSignerResult);
    }

    @PostMapping
    public ApiResponse<SystemTypeSignerResult> create(@Valid @RequestBody SystemTypeSignerCreateRequest request) {
        SystemTypeSignerCreateCommand command = systemTypeSignerRestMapper.toCreateCommand(request);
        SystemTypeSignerResult persist = systemTypeSignerService.createSystemTypeSigner(command);
        return ApiResponse.created(persist, messageResource.getMessage(SYSTEM_SIGN_SIGNER_CREATION_SUCCESSFULLY_MESSAGE));
    }

    @PutMapping("/{id}")
    public ApiResponse<SystemTypeSignerResult> update(@PathVariable Integer id, @Valid @RequestBody SystemTypeSignerUpdateRequest request) {
        SystemTypeSignerUpdateCommand updateCommand = systemTypeSignerRestMapper.toUpdateCommand(request);
        SystemTypeSignerResult systemTypeSignerResult = systemTypeSignerService.updateSystemTypeSigner(id, updateCommand);
        return ApiResponse.ok(systemTypeSignerResult);
    }
}
