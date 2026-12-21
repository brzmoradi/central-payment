package ir.tamin.finance.payment.rest.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.state.PaymentStatesResult;
import ir.tamin.finance.payment.service.PaymentStatesService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/${central-payment.version}/payment")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class PaymentStatesController {

    private final PaymentStatesService paymentStatesService;

    @RolesAllowed(RoleConstants.ADMIN)
    @GetMapping("/{id}/states")
    public ApiResponse<PagedResult<PaymentStatesResult>> getPaymentStates(@PathVariable Long id) {
        return ApiResponse.ok(paymentStatesService.getPaymentStates(id));
    }
}
