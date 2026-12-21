package ir.tamin.finance.payment.rest.controller.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.RejectedReasonTypeResult;

@Tag(name = "bank rejected reason type")
public interface BankRejectedReasonTypeDocument {
    @Operation(summary = "دلایل بازگشت پرداخت بانکی")
    ApiResponse<PagedResult<RejectedReasonTypeResult>> getAll();
}
