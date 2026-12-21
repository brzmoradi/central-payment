package ir.tamin.finance.payment.rest.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeCreationResult;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeGetAllResult;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeResult;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeUpdateResult;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.dto.systemtype.SystemTypeCreationRequest;
import ir.tamin.finance.payment.rest.dto.systemtype.SystemTypeUpdateRequest;
import ir.tamin.finance.payment.rest.mapper.PagedRestMapper;
import ir.tamin.finance.payment.rest.mapper.SystemTypeRestMapper;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static ir.tamin.finance.payment.constant.Messages.SYSTEM_TYPE_CREATION_SUCCESSFULLY_MESSAGE;
import static ir.tamin.finance.payment.constant.Messages.SYSTEM_TYPE_DELETE_SUCCESSFULLY_MESSAGE;
import static ir.tamin.finance.payment.constant.Messages.SYSTEM_TYPE_UPDATE_SUCCESSFULLY_MESSAGE;
import static ir.tamin.finance.payment.constant.RoleConstants.ADMIN;
import static ir.tamin.finance.payment.constant.RoleConstants.DEFAULT_ROLE;
import static ir.tamin.finance.payment.constant.RoleConstants.OWNER;

@RestController
@RequestMapping("/${central-payment.version}/system-type")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class SystemTypeController {

    private final MessageResourceHelper messageResourceHelper;
    private final SystemTypeService systemTypeService;
    private final SystemTypeRestMapper systemTypeRestMapper;
    private final PagedRestMapper pagedRestMapper;

    @RolesAllowed({ADMIN, OWNER})
    @PostMapping
    public ApiResponse<SystemTypeCreationResult> create(@RequestBody @Validated SystemTypeCreationRequest request) {
        var command = systemTypeRestMapper.toCreationSystemTypeCommand(request);
        var result = systemTypeService.createSystemType(command);

        return ApiResponse.created(result, messageResourceHelper.getMessage(SYSTEM_TYPE_CREATION_SUCCESSFULLY_MESSAGE));
    }

    @RolesAllowed({ADMIN, OWNER})
    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable("id") Integer id) {
        systemTypeService.deleteSystemTypeById(id);

        return ApiResponse.ok(messageResourceHelper.getMessage(SYSTEM_TYPE_DELETE_SUCCESSFULLY_MESSAGE));
    }

    @RolesAllowed({ADMIN, OWNER})
    @PutMapping
    public ApiResponse<SystemTypeUpdateResult> update(@RequestBody @Validated SystemTypeUpdateRequest request) {
        var command = systemTypeRestMapper.toSystemTypeUpdateCommand(request);
        var result = systemTypeService.updateSystemType(command);

        return ApiResponse.created(result, messageResourceHelper.getMessage(SYSTEM_TYPE_UPDATE_SUCCESSFULLY_MESSAGE));
    }

    @RolesAllowed({DEFAULT_ROLE})
    @GetMapping("/{id}")
    public ApiResponse<SystemTypeResult> getById(@PathVariable("id") Integer id) {
        var result = systemTypeService.getSystemTypeById(id);

        return ApiResponse.ok(result);
    }

    @RolesAllowed({DEFAULT_ROLE})
    @GetMapping
    public ApiResponse<PagedResult<SystemTypeGetAllResult>> getAll(@ModelAttribute PagedRequest request) {
        var command = pagedRestMapper.toCommand(request);
        var result = systemTypeService.search(command);
        return ApiResponse.ok(result);
    }
}
