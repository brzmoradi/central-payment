package ir.tamin.finance.payment.rest.controller.pension;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.dto.NationalityPaymentGroupResult;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.rest.dto.NationalityPaymentGroupRequest;
import ir.tamin.finance.payment.rest.dto.PaymentGroupExportFileRequest;
import ir.tamin.finance.payment.service.PaymentGroupNationalityCountService;
import ir.tamin.finance.payment.service.pension.PensionGenerateFilePaymentGroupService;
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
@RequestMapping(value = "/${path.pension}/file-generate")
@RequiredArgsConstructor
public class PensionFileGeneratePaymentGroupController {

    private final PensionGenerateFilePaymentGroupService pensionGenerateFilePaymentGroupService;
    private final MessageResourceHelper messageResourceHelper;
    private final PaymentGroupNationalityCountService paymentGroupNationalityCountService;

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @PostMapping("/payment-group/{groupId}/control")
    public ApiResponse generateControlFiles(@PathVariable Long groupId,
                                            @Valid @RequestBody PaymentGroupExportFileRequest paymentGroupExportFileRequest) {
        pensionGenerateFilePaymentGroupService.control(groupId, paymentGroupExportFileRequest.getExportFileStrategy());
        return ApiResponse.ok(messageResourceHelper.getMessage("success"));
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @PostMapping("/payment-group/{groupId}/payment")
    public ApiResponse generatePaymentFiles(@PathVariable Long groupId,
                                            @Valid @RequestBody PaymentGroupExportFileRequest paymentGroupExportFileRequest) {
        pensionGenerateFilePaymentGroupService.payment(groupId, paymentGroupExportFileRequest.getExportFileStrategy());
        return ApiResponse.ok(messageResourceHelper.getMessage("success"));
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.PENSION_ADMIN})
    @PostMapping("/payment-group/{paymentGroupId}/nationality/count")
    public ApiResponse<NationalityPaymentGroupResult> getPaymentGroupNationalityCount(@PathVariable Long paymentGroupId, @RequestBody NationalityPaymentGroupRequest nationalityPaymentGroupRequest) {
        var response = paymentGroupNationalityCountService.getCount(paymentGroupId, nationalityPaymentGroupRequest.getFileType(), SystemTypeEnum.PENSION);
        return ApiResponse.ok(response);
    }
}
