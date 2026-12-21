package ir.tamin.finance.payment.rest.controller.pension;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.PensionPaymentResult;
import ir.tamin.finance.payment.enums.RejectReasonType;
import ir.tamin.finance.payment.rest.dto.bank.BankRejectedReasonTypeAnalyseRequest;
import ir.tamin.finance.payment.rest.dto.bank.BankRejectedReasonTypeRequest;
import ir.tamin.finance.payment.service.group.BankBankRejectedReasonPensionPaymentFileProcessorService;
import ir.tamin.finance.payment.util.Base64Utils;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.ByteArrayInputStream;

@RestController
@RequestMapping(value = "/v1/pension/payment-group/")
@RequiredArgsConstructor
public class BankRejectedReasonPaymentFileController {

    private final BankBankRejectedReasonPensionPaymentFileProcessorService bankRejectedReasonPensionPaymentFileProcessorService;


    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER , RoleConstants.PENSION_ADMIN})
    @PostMapping("/{groupId}/rejected/file")
    public ApiResponse<PagedResult<PensionPaymentResult>> query(@PathVariable Long groupId, @RequestBody BankRejectedReasonTypeAnalyseRequest request) throws Exception {
        byte[] decode = Base64Utils.decode(request.getFileContent());
        PagedResult<PensionPaymentResult> listByRejectedExelFile;
        try (var inputStream = new ByteArrayInputStream(decode)) {
            listByRejectedExelFile = bankRejectedReasonPensionPaymentFileProcessorService
                    .getListByRejectedExelFile(groupId, inputStream);
            return ApiResponse.ok(listByRejectedExelFile);
        }
    }
    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER , RoleConstants.PENSION_ADMIN})
    @PostMapping("/{groupId}/rejected/file/commit")
    public ApiResponse<?> commitBankRejected(@PathVariable Long groupId,
                                             @RequestBody @Valid BankRejectedReasonTypeRequest rejectedReasonTypeRequest) throws Exception {
        byte[] decode = Base64Utils.decode(rejectedReasonTypeRequest.getFileContent());
        try (var inputStream = new ByteArrayInputStream(decode)) {
            bankRejectedReasonPensionPaymentFileProcessorService
                    .commitBankRejectedFile(groupId, RejectReasonType.getByName(rejectedReasonTypeRequest.getRejectedReasonType()), inputStream);
        }
        return ApiResponse.ok();
    }
}
