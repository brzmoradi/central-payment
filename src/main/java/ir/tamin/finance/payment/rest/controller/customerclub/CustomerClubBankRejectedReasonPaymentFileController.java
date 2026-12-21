package ir.tamin.finance.payment.rest.controller.customerclub;

import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.customerclub.CustomerClubPaymentResult;
import ir.tamin.finance.payment.enums.RejectReasonType;
import ir.tamin.finance.payment.rest.dto.bank.BankRejectedReasonTypeAnalyseRequest;
import ir.tamin.finance.payment.rest.dto.bank.BankRejectedReasonTypeRequest;
import ir.tamin.finance.payment.service.customerclub.CustomerClubBankBankRejectedReasonPaymentFileProcessorService;
import ir.tamin.finance.payment.util.Base64Utils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.ByteArrayInputStream;

@RestController
@RequestMapping(value = "/v1/customer-club/payment-group/")
@RequiredArgsConstructor
public class CustomerClubBankRejectedReasonPaymentFileController {

    private final CustomerClubBankBankRejectedReasonPaymentFileProcessorService customerClubBankBankRejectedReasonPaymentFileProcessorService;

    @PostMapping("/{groupId}/rejected/file")
    public ApiResponse<PagedResult<CustomerClubPaymentResult>> query(@PathVariable Long groupId, @RequestBody BankRejectedReasonTypeAnalyseRequest request) throws Exception {
        byte[] decode = Base64Utils.decode(request.getFileContent());
        PagedResult<CustomerClubPaymentResult> listByRejectedExelFile;
        try (var inputStream = new ByteArrayInputStream(decode)) {
            listByRejectedExelFile = customerClubBankBankRejectedReasonPaymentFileProcessorService
                    .getListByRejectedExelFile(groupId, inputStream);
            return ApiResponse.ok(listByRejectedExelFile);
        }
    }

    @PostMapping("/{groupId}/rejected/file/commit")
    public ApiResponse<?> commitBankRejected(@PathVariable Long groupId,
                                             @RequestBody @Valid BankRejectedReasonTypeRequest rejectedReasonTypeRequest) throws Exception {
        byte[] decode = Base64Utils.decode(rejectedReasonTypeRequest.getFileContent());
        try (var inputStream = new ByteArrayInputStream(decode)) {
            customerClubBankBankRejectedReasonPaymentFileProcessorService
                    .commitBankRejectedFile(groupId, RejectReasonType.getByName(rejectedReasonTypeRequest.getRejectedReasonType()), inputStream);
        }
        return ApiResponse.ok();
    }
}
