package ir.tamin.finance.payment.rest.controller;

import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.RejectedReasonTypeResult;
import ir.tamin.finance.payment.rest.controller.swagger.BankRejectedReasonTypeDocument;
import ir.tamin.finance.payment.service.BankRejectedReasonTypeService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/v1/rejected-payment/rejected-reason-type")
public class BankBankRejectedReasonTypeController implements BankRejectedReasonTypeDocument {

    private final BankRejectedReasonTypeService bankRejectedReasonTypeService;

    @RolesAllowed({RoleConstants.DEFAULT_ROLE})
    @GetMapping
    public ApiResponse<PagedResult<RejectedReasonTypeResult>> getAll() {
        return ApiResponse.ok(bankRejectedReasonTypeService.getAll());
    }

}
