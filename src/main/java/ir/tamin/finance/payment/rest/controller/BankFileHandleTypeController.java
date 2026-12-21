package ir.tamin.finance.payment.rest.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.tamin.finance.payment.constant.RoleConstants;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.bank.file.BankFileHandleTypeResult;
import ir.tamin.finance.payment.service.BankFileHandleTypeService;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping(value = "/${central-payment.version}/bank-file-handle-type")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class BankFileHandleTypeController {

    private final BankFileHandleTypeService bankFileHandleTypeService;

    @RolesAllowed({RoleConstants.DEFAULT_ROLE})
    @GetMapping
    public ApiResponse<PagedResult<BankFileHandleTypeResult>> getBankFileHandleTypes() {
        PagedResult<BankFileHandleTypeResult> result = bankFileHandleTypeService.getAll();
        return ApiResponse.ok(result);
    }

}
