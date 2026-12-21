package ir.tamin.finance.payment.rest.controller;

import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.PaymentResult;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupResult;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupStatesResult;
import ir.tamin.finance.payment.enums.PaymentGroupStatus;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.rest.controller.swagger.PaymentGroupDocument;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.dto.common.FileResponse;
import ir.tamin.finance.payment.rest.mapper.PagedRestMapper;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.PaymentGroupStatesService;
import ir.tamin.finance.payment.service.RemovePaymentService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static ir.tamin.finance.payment.constant.GeneralConstants.PDF_MIME_TYPE;
import static ir.tamin.finance.payment.constant.RoleConstants.ADMIN;
import static ir.tamin.finance.payment.constant.RoleConstants.OWNER;


@RestController
@RequestMapping(value = "/${central-payment.version}/payments/group")
@RequiredArgsConstructor
public class PaymentGroupController implements PaymentGroupDocument {
    private final PaymentGroupService paymentGroupDetailService;
    private final RemovePaymentService removePaymentService;
    private final PagedRestMapper pagedRestMapper;

    @RolesAllowed({ADMIN, OWNER})
    @GetMapping("/search/banks/pdf")
    public ApiResponse<FileResponse> generatePDFBySearchBankBased(@ModelAttribute PagedRequest request) throws Exception {
        var base64String = paymentGroupDetailService.generatePDFBySearchBankBased(pagedRestMapper.toCommand(request));
        return ApiResponse.ok(new FileResponse(base64String, PDF_MIME_TYPE));
    }

    @RolesAllowed({ADMIN, OWNER})
    @GetMapping("/search/martyr/pdf")
    public ApiResponse<FileResponse> generatePDFBySearchMartyrFoundationBased(@ModelAttribute PagedRequest request) throws Exception {
        var base64String = paymentGroupDetailService.generatePDFBySearchMartyrFoundationBased(pagedRestMapper.toCommand(request));
        return ApiResponse.ok(new FileResponse(base64String, PDF_MIME_TYPE));
    }

    @RolesAllowed({ADMIN, OWNER})
    @GetMapping("/{id}")
    public ApiResponse<PaymentGroupResult> getPaymentGroup(@PathVariable Long id) {
        var paymentGroupResult = paymentGroupDetailService.getPaymentGroupById(id);
        return ApiResponse.ok(paymentGroupResult);
    }

    @RolesAllowed({ADMIN, OWNER})
    @DeleteMapping("{paymentGroupId}/payment/{paymentId}")
    public ApiResponse<PaymentResult> removePayment(@PathVariable Long paymentGroupId, @PathVariable Long paymentId) {
        PaymentResult paymentResult = removePaymentService.removePaymentFromPaymentGroupWithCalculateFromInit(paymentId, paymentGroupId);
        return ApiResponse.ok(paymentResult);
    }
    @PutMapping("/{paymentGroupId}/{paymentGroupStatus}/{paymentStatus}")
    public ApiResponse<Void> updatePaymentGroupStatus(@PathVariable Long paymentGroupId,
                                                      @PathVariable String paymentGroupStatus,
                                                      @PathVariable String paymentStatus) {
        paymentGroupDetailService.updatePaymentGroupStatus(paymentGroupId, PaymentGroupStatus.valueOf(paymentGroupStatus),
                PaymentStatus.valueOf(paymentStatus));
        return ApiResponse.ok();
    }

}
