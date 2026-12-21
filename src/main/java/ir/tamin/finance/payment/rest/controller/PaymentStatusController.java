package ir.tamin.finance.payment.rest.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.PaymentStatusWrapperResult;
import ir.tamin.finance.payment.service.PaymentStatusWrapperService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/${central-payment.version}/payments/payment-statuses")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class PaymentStatusController {

    private final PaymentStatusWrapperService paymentStatusWrapperService;

    @RolesAllowed({RoleConstants.DEFAULT_ROLE})
    @GetMapping
    public ApiResponse<PagedResult<PaymentStatusWrapperResult>> getAll() {
        var paymentStatuses = paymentStatusWrapperService.getAll();
        return ApiResponse.ok(paymentStatuses);
    }
}
