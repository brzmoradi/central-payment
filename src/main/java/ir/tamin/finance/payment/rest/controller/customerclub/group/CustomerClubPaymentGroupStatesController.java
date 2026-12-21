package ir.tamin.finance.payment.rest.controller.customerclub.group;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupStatesResult;
import ir.tamin.finance.payment.service.customerclub.CustomerClubPaymentGroupStateService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "${path.customer-club}/payment-group")
@RequiredArgsConstructor
public class CustomerClubPaymentGroupStatesController {

    private final CustomerClubPaymentGroupStateService customerClubPaymentGroupStateService;

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @GetMapping("/{id}/states")
    public ApiResponse<PagedResult<PaymentGroupStatesResult>> getPaymentGroupStates(@PathVariable Long id) {
        var allPaymentGroupStates = customerClubPaymentGroupStateService.getAllPaymentGroupStates(id);
        return ApiResponse.ok(allPaymentGroupStates);
    }
}
