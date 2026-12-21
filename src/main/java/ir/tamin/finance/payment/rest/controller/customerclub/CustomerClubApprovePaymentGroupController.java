package ir.tamin.finance.payment.rest.controller.customerclub;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.rest.controller.swagger.ApprovePaymentGroupDocument;
import ir.tamin.finance.payment.rest.dto.payment.ApprovedPaidDescriptionRequest;
import ir.tamin.finance.payment.service.customerclub.CustomerClubApprovePaymentGroupService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/v1/customer-club/approve-paid")
@RequiredArgsConstructor
public class CustomerClubApprovePaymentGroupController implements ApprovePaymentGroupDocument {

    private final MessageResourceHelper messageResourceHelper;
    private final CustomerClubApprovePaymentGroupService approvePaymentGroupService;


    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})

    @PostMapping("/payment-group/{groupId}")
    public ApiResponse<String> approvePaymentGroup(@PathVariable Long groupId ,@RequestBody @Valid ApprovedPaidDescriptionRequest request) {
        approvePaymentGroupService.approvePaymentsByPaymentGroupId(groupId, request == null ? null : request.getDescription());
        return ApiResponse.ok(messageResourceHelper.getMessage("payment.group.approved"));
    }
}
