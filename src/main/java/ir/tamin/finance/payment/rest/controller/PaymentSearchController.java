package ir.tamin.finance.payment.rest.controller;

import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.PaymentBranchResult;
import ir.tamin.finance.payment.dto.payment.PaymentProvinceResult;
import ir.tamin.finance.payment.dto.payment.PaymentResult;
import ir.tamin.finance.payment.rest.controller.swagger.PaymentSearchDocument;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.dto.common.FileResponse;
import ir.tamin.finance.payment.rest.mapper.PagedRestMapper;
import ir.tamin.finance.payment.service.PaymentService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static ir.tamin.finance.payment.constant.GeneralConstants.PDF_MIME_TYPE;
import static ir.tamin.finance.payment.constant.RoleConstants.ADMIN;
import static ir.tamin.finance.payment.constant.RoleConstants.OWNER;

@RestController
@RequestMapping(value = "/${central-payment.version}/payments/search")
@RequiredArgsConstructor
public class PaymentSearchController implements PaymentSearchDocument {

    private final PaymentService paymentService;
    private final PagedRestMapper pagedRestMapper;

    @RolesAllowed({ADMIN, OWNER})
    @GetMapping("/group/{groupId}")
    public ApiResponse<PagedResult<PaymentResult>> getPayments(@PathVariable Long groupId, @ModelAttribute PagedRequest pagedRequest) {
        PagedResult<PaymentResult> payments = paymentService.getPaymentsByGroupId(groupId
                , pagedRestMapper.toCommand(pagedRequest));
        return ApiResponse.ok(payments);
    }

    @RolesAllowed({ADMIN, OWNER})
    @GetMapping("/province")
    public ApiResponse<PagedResult<PaymentProvinceResult>> searchProvincesPayments(@ModelAttribute PagedRequest pagedRequest) {
        PagedResult<PaymentProvinceResult> payments = paymentService.searchProvincesPayments(pagedRestMapper.toCommand(pagedRequest));

        return ApiResponse.ok(payments);
    }

    @RolesAllowed({ADMIN, OWNER})
    @GetMapping("/province/pdf")
    public ApiResponse<FileResponse> generatePDFBySearchProvincesPayments(@ModelAttribute PagedRequest pagedRequest) throws Exception {
        var base64String = paymentService.generatePDFBySearchProvincesPayments(pagedRestMapper.toCommand(pagedRequest));
        return ApiResponse.ok(new FileResponse(base64String, PDF_MIME_TYPE));
    }

    @RolesAllowed({ADMIN, OWNER})
    @GetMapping("/branch")
    public ApiResponse<PagedResult<PaymentBranchResult>> searchBranchesPayments(@ModelAttribute PagedRequest pagedRequest) {
        PagedResult<PaymentBranchResult> payments = paymentService.searchBranchesPayments(pagedRestMapper.toCommand(pagedRequest));

        return ApiResponse.ok(payments);
    }

    @RolesAllowed({ADMIN, OWNER})
    @GetMapping("/branch/pdf")
    public ApiResponse<FileResponse> generatePDFBySearchBranchesPayments(@ModelAttribute PagedRequest pagedRequest) throws Exception {
        var base64String = paymentService.generatePDFBySearchBranchesPayments(pagedRestMapper.toCommand(pagedRequest));
        return ApiResponse.ok(new FileResponse(base64String, PDF_MIME_TYPE));
    }
}
