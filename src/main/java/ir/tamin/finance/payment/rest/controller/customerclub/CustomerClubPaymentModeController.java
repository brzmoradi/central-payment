package ir.tamin.finance.payment.rest.controller.customerclub;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.systemtype.paymentmode.SystemTypePaymentModeResult;
import ir.tamin.finance.payment.service.customerclub.CustomerClubSystemTypePaymentModeService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static ir.tamin.finance.payment.constant.RoleConstants.ADMIN;
import static ir.tamin.finance.payment.constant.RoleConstants.OWNER;

@RestController
@RequestMapping(value = "/v1/customer-club/payment-modes")
@RequiredArgsConstructor
public class CustomerClubPaymentModeController {

    private final CustomerClubSystemTypePaymentModeService service;

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER,RoleConstants.CUSTOMER_CLUB_ADMIN})
    @GetMapping
    public ApiResponse<PagedResult<SystemTypePaymentModeResult>> getCustomerClubPaymentModes() {
        return ApiResponse.ok(service.getPaymentModes());
    }
}
