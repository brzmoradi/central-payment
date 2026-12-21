package ir.tamin.finance.payment.rest.controller.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.AccountTypeWrapperResult;
import ir.tamin.finance.payment.rest.controller.swagger.constant.DocumentConstant;

@SecurityRequirement(name = "bearerAuth")
@Tag(name="Account Type",description = DocumentConstant.ACCOUNT_TYPE)
public interface AccountTypeDocument {

    @Operation(description = DocumentConstant.ACCOUNT_TYPE_DESCRIPTION)
    ApiResponse<PagedResult<AccountTypeWrapperResult>> getAll();
}
