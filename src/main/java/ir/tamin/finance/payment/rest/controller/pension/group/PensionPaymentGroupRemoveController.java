package ir.tamin.finance.payment.rest.controller.pension.group;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupStatesResult;
import ir.tamin.finance.payment.service.pension.PensionPaymentGroupRemoveService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "${path.pension}/payment-group")
@RequiredArgsConstructor
public class PensionPaymentGroupRemoveController {

    private final PensionPaymentGroupRemoveService pensionPaymentGroupRemoveService;

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @DeleteMapping("/{id}")
    public ApiResponse<PagedResult<PaymentGroupStatesResult>> removePaymentGroup(@PathVariable Long id) {
        pensionPaymentGroupRemoveService.removePaymentGroup(id);
        return ApiResponse.ok();
    }

}
