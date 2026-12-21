package ir.tamin.finance.payment.rest.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.returnedpayment.ReturnTypeResult;
import ir.tamin.finance.payment.service.ReturnTypeWrapperService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/${central-payment.version}/return-type")
@SecurityRequirement(name = "bearerAuth")
public class ReturnTypeController {

    private final ReturnTypeWrapperService returnTypeWrapperService;

    @RolesAllowed({RoleConstants.DEFAULT_ROLE})
    @GetMapping
    public ApiResponse<PagedResult<ReturnTypeResult>> getAll() {
        var result = returnTypeWrapperService.getAll();
        return ApiResponse.ok(result);
    }
}
