package ir.tamin.finance.payment.rest.controller.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.PaymentSourceResult;
import ir.tamin.finance.payment.rest.controller.swagger.constant.DocumentConstant;

@SecurityRequirement(name = "bearerAuth")
@Tag(name="Payment Source",description = DocumentConstant.PAYMENT_SOURCE)
public interface PaymentSourceDocument {

    @Operation(description = DocumentConstant.PAYMENT_SOURCE_DESCRIPTION)
    ApiResponse<PagedResult<PaymentSourceResult>> getAllPaymentSources();
}
