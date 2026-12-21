package ir.tamin.finance.payment.rest.controller.customerclub.group;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupStatesResult;
import ir.tamin.finance.payment.service.customerclub.CustomerClubPaymentGroupRemoveService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "${path.customer-club}/payment-group")
@RequiredArgsConstructor
public class CustomerClubPaymentGroupRemoveController {

    private final CustomerClubPaymentGroupRemoveService customerClubPaymentGroupRemoveService;

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @DeleteMapping("/{groupId}")
    public ApiResponse<PagedResult<PaymentGroupStatesResult>> removePaymentGroup(@PathVariable Long groupId) {
        customerClubPaymentGroupRemoveService.removePaymentGroup(groupId);
        return ApiResponse.ok();
    }
}
