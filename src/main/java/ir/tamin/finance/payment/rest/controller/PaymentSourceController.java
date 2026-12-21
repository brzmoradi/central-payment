package ir.tamin.finance.payment.rest.controller;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.PaymentSourceResult;
import ir.tamin.finance.payment.rest.controller.swagger.PaymentSourceDocument;
import ir.tamin.finance.payment.service.PaymentSourceService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/${central-payment.version}/payment-source")
@RequiredArgsConstructor
public class PaymentSourceController implements PaymentSourceDocument {

    private final PaymentSourceService paymentSourceService;

    @RolesAllowed({RoleConstants.DEFAULT_ROLE})
    @GetMapping
    public ApiResponse<PagedResult<PaymentSourceResult>> getAllPaymentSources() {
        return ApiResponse.ok(paymentSourceService.getAll());
    }
}
