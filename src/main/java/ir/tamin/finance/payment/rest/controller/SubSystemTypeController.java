package ir.tamin.finance.payment.rest.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.subsystemtype.SubSystemTypeCreationResult;
import ir.tamin.finance.payment.dto.subsystemtype.SubSystemTypeGetAllResult;
import ir.tamin.finance.payment.dto.subsystemtype.SubSystemTypeResult;
import ir.tamin.finance.payment.dto.subsystemtype.SubSystemTypeUpdateResult;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.dto.subsystemtype.SubSystemTypeCreationRequest;
import ir.tamin.finance.payment.rest.dto.subsystemtype.SubSystemTypeUpdateRequest;
import ir.tamin.finance.payment.rest.mapper.PagedRestMapper;
import ir.tamin.finance.payment.rest.mapper.SubSystemTypeRestMapper;
import ir.tamin.finance.payment.service.SubSystemTypeService;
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

import static ir.tamin.finance.payment.constant.Messages.SUB_SYSTEM_TYPE_CREATION_SUCCESSFULLY_MESSAGE;
import static ir.tamin.finance.payment.constant.Messages.SUB_SYSTEM_TYPE_DELETE_SUCCESSFULLY_MESSAGE;
import static ir.tamin.finance.payment.constant.Messages.SUB_SYSTEM_TYPE_UPDATE_SUCCESSFULLY_MESSAGE;
import static ir.tamin.finance.payment.constant.RoleConstants.ADMIN;
import static ir.tamin.finance.payment.constant.RoleConstants.DEFAULT_ROLE;
import static ir.tamin.finance.payment.constant.RoleConstants.OWNER;

@RestController
@RequestMapping("/${central-payment.version}/sub-system-type")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class SubSystemTypeController {

    private final MessageResourceHelper messageResourceHelper;
    private final SubSystemTypeRestMapper subSystemTypeRestMapper;
    private final PagedRestMapper pagedRestMapper;
    private final SubSystemTypeService subSystemTypeService;

    @RolesAllowed({ADMIN, OWNER})
    @PostMapping
    public ApiResponse<SubSystemTypeCreationResult> create(@RequestBody @Validated SubSystemTypeCreationRequest request) {
        var command = subSystemTypeRestMapper.toSubSystemTypeCreationCommand(request);
        var result = subSystemTypeService.createSubSystemType(command);

        return ApiResponse.created(result, messageResourceHelper.getMessage(SUB_SYSTEM_TYPE_CREATION_SUCCESSFULLY_MESSAGE));
    }

    @RolesAllowed({ADMIN, OWNER})
    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable("id") Integer id) {
        subSystemTypeService.deleteSubSystemTypeById(id);

        return ApiResponse.ok(messageResourceHelper.getMessage(SUB_SYSTEM_TYPE_DELETE_SUCCESSFULLY_MESSAGE));
    }

    @RolesAllowed({ADMIN, OWNER})
    @PutMapping
    public ApiResponse<SubSystemTypeUpdateResult> update(@RequestBody @Validated SubSystemTypeUpdateRequest request) {
        var command = subSystemTypeRestMapper.toSubSystemTypeUpdateCommand(request);
        var result = subSystemTypeService.updateSubSystemType(command);

        return ApiResponse.created(result, messageResourceHelper.getMessage(SUB_SYSTEM_TYPE_UPDATE_SUCCESSFULLY_MESSAGE));
    }

    @RolesAllowed({DEFAULT_ROLE})
    @GetMapping("/{id}")
    public ApiResponse<SubSystemTypeResult> getById(@PathVariable("id") Integer id) {
        var result = subSystemTypeService.getSubSystemTypeById(id);

        return ApiResponse.ok(result);
    }

    @RolesAllowed({DEFAULT_ROLE})
    @GetMapping
    public ApiResponse<PagedResult<SubSystemTypeGetAllResult>> getAll(@ModelAttribute PagedRequest request) {
        var command = pagedRestMapper.toCommand(request);
        var result = subSystemTypeService.search(command);

        return ApiResponse.ok(result);
    }
}
