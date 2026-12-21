package ir.tamin.finance.payment.rest.controller.customerclub.group;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupStatesResult;
import ir.tamin.finance.payment.service.customerclub.CustomerClubPaymentGroupRemovePaymentService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "${path.customer-club}/payment-group")
@RequiredArgsConstructor
public class CustomerClubPaymentGroupRemovePaymentController {

    private final CustomerClubPaymentGroupRemovePaymentService customerClubPaymentGroupRemovePaymentService;

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @DeleteMapping("/{groupId}/payment/{paymentId}")
    public ApiResponse<PagedResult<PaymentGroupStatesResult>> removePaymentFromPaymentGroup(@PathVariable Long paymentId, @PathVariable Long groupId) {
        customerClubPaymentGroupRemovePaymentService.removePaymentFromPaymentGroupWithCalculateFromInit(paymentId, groupId);
        return ApiResponse.ok();
    }

}
