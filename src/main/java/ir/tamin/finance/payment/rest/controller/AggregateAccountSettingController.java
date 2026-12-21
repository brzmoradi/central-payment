package ir.tamin.finance.payment.rest.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.audit.AuditResult;
import ir.tamin.finance.payment.dto.payment.setting.AggregateAccountSettingAuditResult;
import ir.tamin.finance.payment.dto.payment.setting.AggregateAccountSettingResult;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.dto.aggregateaccount.CreateAggregateAccountSettingRequest;
import ir.tamin.finance.payment.rest.dto.aggregateaccount.UpdateAggregateAccountSettingRequest;
import ir.tamin.finance.payment.rest.mapper.AggregateAccountSettingRestMapper;
import ir.tamin.finance.payment.rest.mapper.PagedRestMapper;
import ir.tamin.finance.payment.service.AggregateAccountSettingService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/${central-payment.version}/aggregate-account-setting")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class AggregateAccountSettingController {

    private final AggregateAccountSettingService aggregateAccountSettingService;
    private final AggregateAccountSettingRestMapper mapper;
    private final PagedRestMapper pagedRestMapper;
    private final MessageResourceHelper messageResourceHelper;

    @RolesAllowed({RoleConstants.DEFAULT_ROLE})
    @GetMapping("/{id}")
    public ApiResponse<AggregateAccountSettingResult> get(@PathVariable Long id) {
        var settingPaymentGroupResult = aggregateAccountSettingService.get(id);
        return ApiResponse.ok(settingPaymentGroupResult);
    }

    @RolesAllowed({RoleConstants.DEFAULT_ROLE})
    @GetMapping("/{id}/rev")
    public ApiResponse<PagedResult<AuditResult<AggregateAccountSettingAuditResult>>> getRevision(@PathVariable Long id) {
        var settingPaymentGroupResult = aggregateAccountSettingService.getRevisions(id);
        return ApiResponse.ok(settingPaymentGroupResult);
    }

    @RolesAllowed({RoleConstants.DEFAULT_ROLE})
    @GetMapping("/search")
    public ApiResponse<PagedResult<AggregateAccountSettingResult>> search(@ModelAttribute PagedRequest request) {
        var settingPaymentGroupResult = aggregateAccountSettingService.search(pagedRestMapper.toCommand(request));
        return ApiResponse.ok(settingPaymentGroupResult);
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER})
    @PostMapping
    public ApiResponse<AggregateAccountSettingResult> create(@Valid @RequestBody CreateAggregateAccountSettingRequest request) {
        var settingPaymentGroupResult = aggregateAccountSettingService.create(mapper.toCommand(request));
        return ApiResponse.ok(settingPaymentGroupResult);
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER})
    @PutMapping("/{id}")
    public ApiResponse<AggregateAccountSettingResult> update(@PathVariable Long id, @RequestBody UpdateAggregateAccountSettingRequest request) {
        var settingPaymentGroupResult = aggregateAccountSettingService.update(id, mapper.toCommand(request));
        return ApiResponse.ok(settingPaymentGroupResult);
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER})
    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        aggregateAccountSettingService.delete(id);
        return ApiResponse.ok(messageResourceHelper.getMessage("payment.group.setting.deleted.success"));
    }
}
