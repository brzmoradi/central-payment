package ir.tamin.finance.payment.rest.controller.pension;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.dto.rejectedpayment.CreateRejectedPaymentResult;
import ir.tamin.finance.payment.rest.dto.customerclub.rejectpayment.RequestRejectPaymentRequest;
import ir.tamin.finance.payment.service.pension.PensionPaymentOriginSystemRejectService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "${path.pension}/origin-system/rquest-reject-payment")
@RequiredArgsConstructor
public class PensionPaymentOriginSystemRejectController {

    private final PensionPaymentOriginSystemRejectService pensionPaymentOriginSystemRejectService;

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @PostMapping
    public ApiResponse<?> rejectPayment(@Valid @RequestBody RequestRejectPaymentRequest request) {
        CreateRejectedPaymentResult result = pensionPaymentOriginSystemRejectService.rejectedFromOriginSystem(request.referenceId(), request.systemTypeCode(), request.description());
        return ApiResponse.ok(result);
    }

}
