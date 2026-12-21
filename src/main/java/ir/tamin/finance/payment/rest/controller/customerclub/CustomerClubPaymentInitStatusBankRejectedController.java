package ir.tamin.finance.payment.rest.controller.customerclub;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.PensionPaymentResult;
import ir.tamin.finance.payment.dto.payment.customerclub.CustomerClubPaymentResult;
import ir.tamin.finance.payment.rest.dto.ExecuteBankRejectedPensionPaymentInitStateRequest;
import ir.tamin.finance.payment.rest.dto.QueryBankRejectedPensionPaymentInitStateRequest;
import ir.tamin.finance.payment.rest.mapper.BankRejectedPensionPaymentInitStateMapper;
import ir.tamin.finance.payment.service.customerclub.CustomerClubPaymentInitStateExecuteBankRejectedService;
import ir.tamin.finance.payment.service.customerclub.CustomerClubPaymentInitStateQueryExelBankRejectedService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/v1/customer-club/payments/init-status/rejected-bank")
@RequiredArgsConstructor
public class CustomerClubPaymentInitStatusBankRejectedController {

    private final CustomerClubPaymentInitStateExecuteBankRejectedService service;
    private final BankRejectedPensionPaymentInitStateMapper mapper;
    private final CustomerClubPaymentInitStateQueryExelBankRejectedService customerClubPaymentInitStateQueryExelBankRejectedService;


    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @PostMapping
    public ApiResponse<PagedResult<CustomerClubPaymentResult>> query(
            @RequestBody QueryBankRejectedPensionPaymentInitStateRequest request) {
        var result = service.query(mapper.toCommand(request));
        return ApiResponse.ok(result);
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @PostMapping("/exel")
    public ResponseEntity<byte[]> exelReport(@Valid @RequestBody ExecuteBankRejectedPensionPaymentInitStateRequest request) {
        var fileResult = customerClubPaymentInitStateQueryExelBankRejectedService.exelReport(mapper.toCommand(request));
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + fileResult.fileName() + "\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(fileResult.fileBytes());
    }

    @RolesAllowed({RoleConstants.ADMIN, RoleConstants.OWNER, RoleConstants.CUSTOMER_CLUB_ADMIN})
    @PostMapping("/commit")
    public ApiResponse<PagedResult<PensionPaymentResult>> execute(@Valid @RequestBody ExecuteBankRejectedPensionPaymentInitStateRequest request) {
        service.execute(mapper.toCommand(request));
        return ApiResponse.ok();
    }

}
