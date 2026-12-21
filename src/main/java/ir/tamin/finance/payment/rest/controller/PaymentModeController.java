package ir.tamin.finance.payment.rest.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.PaymentModeResult;
import ir.tamin.finance.payment.service.PaymentModeWrapperService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/${central-payment.version}/payments/payment-modes")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class PaymentModeController {

    private final PaymentModeWrapperService paymentModeService;

    @RolesAllowed({RoleConstants.DEFAULT_ROLE})
    @GetMapping
    public ApiResponse<PagedResult<PaymentModeResult>> getAllPaymentModes() {
        return ApiResponse.ok(paymentModeService.getAll());
    }
}
