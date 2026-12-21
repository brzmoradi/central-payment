package ir.tamin.finance.payment.rest.controller.customerclub;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.rest.controller.swagger.SentToSystemPaymentGroupDocument;
import ir.tamin.finance.payment.service.customerclub.CustomerClubSentToSystemPaymentGroupService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/v1/customer-club/sent-to-system")
@RequiredArgsConstructor
public class CustomerClubSentToSystemPaymentGroupController implements SentToSystemPaymentGroupDocument {

    private final MessageResourceHelper messageHelper;
    private final CustomerClubSentToSystemPaymentGroupService service;


    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @PostMapping("/payment-group/{groupId}")
    public ApiResponse<String> sentToSystem(@PathVariable Long groupId) {
        service.sentToSystemPaymentsByPaymentGroupId(groupId, null);
        return ApiResponse.ok(messageHelper.getMessage("payment.group.sent.to.system"));
    }
}
