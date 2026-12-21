package ir.tamin.finance.payment.rest.controller.customerclub.group;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.rest.controller.swagger.VerifiedSystemPaymentGroupDocument;
import ir.tamin.finance.payment.rest.dto.VerifiedSystemPaymentGroupDescriptionRequest;
import ir.tamin.finance.payment.service.customerclub.CustomerClubPaymentGroupVerifiedSystemService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/${path.customer-club}")
@RequiredArgsConstructor
public class CustomerClubPaymentGroupVerifiedSystemController implements VerifiedSystemPaymentGroupDocument {

    private final MessageResourceHelper messageHelper;
    private final CustomerClubPaymentGroupVerifiedSystemService service;


    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @PostMapping("/payment-group/{groupId}/verified-system")
    public ApiResponse<String> verifiedSystem(@PathVariable Long groupId, @RequestBody VerifiedSystemPaymentGroupDescriptionRequest request) {
        service.verifiedSystemPaymentsByPaymentGroupId(groupId, request == null ? null : request.getDescription());
        return ApiResponse.ok(messageHelper.getMessage("payment.group.system.verified"));
    }
}
