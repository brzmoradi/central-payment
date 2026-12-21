package ir.tamin.finance.payment.rest.controller.pension;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.systemtype.paymentmode.SystemTypePaymentModeResult;
import ir.tamin.finance.payment.service.pension.PensionSystemTypePaymentModeService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/v1/pension/payment-modes")
@RequiredArgsConstructor
public class PensionPaymentModeController {

    private final PensionSystemTypePaymentModeService service;

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER , RoleConstants.PENSION_ADMIN})
    @GetMapping
    public ApiResponse<PagedResult<SystemTypePaymentModeResult>> getCustomerClubPaymentModes() {
        return ApiResponse.ok(service.getPaymentModes());
    }
}
