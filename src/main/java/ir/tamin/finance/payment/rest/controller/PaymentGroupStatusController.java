package ir.tamin.finance.payment.rest.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.PaymentGroupStatusWrapperResult;
import ir.tamin.finance.payment.service.PaymentGroupStatusWrapperService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/${central-payment.version}/payments/payment-group-statuses")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class PaymentGroupStatusController {

    private final PaymentGroupStatusWrapperService paymentGroupStatusWrapperService;

    @GetMapping
    public ApiResponse<PagedResult<PaymentGroupStatusWrapperResult>> getAll() {
        var paymentStatuses = paymentGroupStatusWrapperService.getAll();
        return ApiResponse.ok(paymentStatuses);
    }
}
