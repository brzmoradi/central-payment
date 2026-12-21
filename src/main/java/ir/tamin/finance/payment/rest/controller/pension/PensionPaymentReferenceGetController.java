package ir.tamin.finance.payment.rest.controller.pension;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.dto.payment.PensionPaymentResult;
import ir.tamin.finance.payment.service.pension.PensionPaymentReferenceGetService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/v1/pension")
@RequiredArgsConstructor
public class PensionPaymentReferenceGetController {

    private final PensionPaymentReferenceGetService pensionPaymentReferenceGetService;

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @GetMapping("/payment/reference/{referenceId}/system-code/{systemCode}")
    public ApiResponse<PensionPaymentResult> getPensionPaymentReference(@PathVariable String referenceId, @PathVariable String systemCode) {
        var pensionPaymentResult = pensionPaymentReferenceGetService.getByReferenceIdAndSystemTypeCode(referenceId, systemCode);
        return ApiResponse.ok(pensionPaymentResult);
    }
}
