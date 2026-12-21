package ir.tamin.finance.payment.rest.controller;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.systemtype.paymentmode.SystemTypePaymentModeResult;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.dto.systemtype.paymentmode.SystemTypePaymentModeCreationRequest;
import ir.tamin.finance.payment.rest.mapper.PagedRestMapper;
import ir.tamin.finance.payment.rest.mapper.SystemTypePaymentModeRestMapper;
import ir.tamin.finance.payment.service.SystemTypePaymentModeService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static ir.tamin.finance.payment.constant.RoleConstants.ADMIN;
import static ir.tamin.finance.payment.constant.RoleConstants.OWNER;

@RestController
@RequestMapping("/${central-payment.version}/payment-mode")
@RequiredArgsConstructor
public class SystemTypePaymentModeController {

    private final SystemTypePaymentModeService service;
    private final SystemTypePaymentModeRestMapper mapper;
    private final PagedRestMapper pagedRestMapper;

    @RolesAllowed({ADMIN, OWNER})
    @GetMapping("/system-type/{systemTypeId}")
    public PagedResult<SystemTypePaymentModeResult> getPaymentModes(@PathVariable Integer systemTypeId) {
        return service.getBySystemTypeId(systemTypeId);
    }

    @ir.tamin.framework.ws.rest.security.RolesAllowed({RoleConstants.DEFAULT_ROLE})
    @PostMapping("/search")
    public ApiResponse<PagedResult<SystemTypePaymentModeResult>> search(@ModelAttribute PagedRequest pagedRequest) {
        var pagedCommand = pagedRestMapper.toCommand(pagedRequest);
        var result = service.search(pagedCommand);
        return ApiResponse.ok(result);
    }

    @PostMapping
    public ApiResponse<SystemTypePaymentModeResult> create(@Valid @RequestBody SystemTypePaymentModeCreationRequest request) {
        var command = mapper.toCommand(request);
        var result = service.create(command);
        return ApiResponse.ok(result);
    }

    @PutMapping("/{id}/toggle-active")
    public ApiResponse<SystemTypePaymentModeResult> toggleActive(@PathVariable Integer id) {
        SystemTypePaymentModeResult result = service.toggleActive(id);
        return ApiResponse.ok(result);
    }

}
