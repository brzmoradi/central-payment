package ir.tamin.finance.payment.rest.controller;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.AccountTypeWrapperResult;
import ir.tamin.finance.payment.enums.AccountType;
import ir.tamin.finance.payment.rest.controller.swagger.AccountTypeDocument;
import ir.tamin.finance.payment.service.AccountTypeWrapperService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/${central-payment.version}/account-type")
@RequiredArgsConstructor
public class AccountTypeController implements AccountTypeDocument {

    private final AccountTypeWrapperService accountTypeWrapperService;

    @RolesAllowed({RoleConstants.DEFAULT_ROLE})
    @GetMapping
    public ApiResponse<PagedResult<AccountTypeWrapperResult>> getAll() {
        var paymentStatuses = accountTypeWrapperService.getAll();
        return ApiResponse.ok(paymentStatuses);
    }

    @RolesAllowed({RoleConstants.DEFAULT_ROLE})
    @GetMapping("/{accountType}")
    public ApiResponse<AccountTypeWrapperResult> get(@PathVariable @Valid AccountType accountType) {
        var paymentStatuses = accountTypeWrapperService.get(accountType);
        return ApiResponse.ok(paymentStatuses);
    }
}
