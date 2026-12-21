package ir.tamin.finance.payment.rest.controller.pension;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.service.pension.PensionSentToSystemPaymentGroupService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/v1/pension/sent-to-system")
@RequiredArgsConstructor
public class PensionSentToSystemPaymentGroupController {

    private final MessageResourceHelper messageHelper;
    private final PensionSentToSystemPaymentGroupService service;


    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @PostMapping("/payment-group/{groupId}")
    public ApiResponse<String> sentToSystem(@PathVariable Long groupId) {
        service.sentToSystemPaymentsByPaymentGroupId(groupId, null);
        return ApiResponse.ok(messageHelper.getMessage("payment.group.sent.to.system"));
    }
}
