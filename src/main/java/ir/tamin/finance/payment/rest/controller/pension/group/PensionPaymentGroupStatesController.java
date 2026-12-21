package ir.tamin.finance.payment.rest.controller.pension.group;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupStatesResult;
import ir.tamin.finance.payment.service.pension.PensionPaymentGroupStateService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "${path.pension}/payment-group")
@RequiredArgsConstructor
public class PensionPaymentGroupStatesController {

    private final PensionPaymentGroupStateService pensionPaymentGroupStateService;

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @GetMapping("/{id}/states")
    public ApiResponse<PagedResult<PaymentGroupStatesResult>> getPaymentGroupStates(@PathVariable Long id) {
        var allPaymentGroupStates = pensionPaymentGroupStateService.getAllPaymentGroupStates(id);
        return ApiResponse.ok(allPaymentGroupStates);
    }
}
