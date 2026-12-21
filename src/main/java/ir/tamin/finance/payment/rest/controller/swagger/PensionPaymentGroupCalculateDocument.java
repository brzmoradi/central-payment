package ir.tamin.finance.payment.rest.controller.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.createlist.CreatePaymentListResult;
import ir.tamin.finance.payment.dto.payment.CalculatePaymentByAlphabetResult;
import ir.tamin.finance.payment.dto.payment.CalculatePaymentByBankResult;
import ir.tamin.finance.payment.dto.payment.CalculatePaymentBySubTypeResult;
import ir.tamin.finance.payment.dto.payment.PensionPaymentResult;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.dto.payment.list.CreatePensionPaymentListRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@SecurityRequirement(name = "bearerAuth")
public interface PensionPaymentGroupCalculateDocument {

    @Operation(summary = "محاسبه لیست مستمری بر اساس بانک")
    ApiResponse<PagedResult<CalculatePaymentByBankResult>> calculatePaymentsByBanks(@Valid @RequestBody CreatePensionPaymentListRequest createPensionPaymentListRequest, @PathVariable Integer systemId);

    @Operation(summary = "محاسبه لیست مستمری بر اساس زیر سیستم ها")
    ApiResponse<PagedResult<CalculatePaymentBySubTypeResult>> calculatePaymentsBySubSystemTypes(@Valid @RequestBody CreatePensionPaymentListRequest createPensionPaymentListRequest, @PathVariable Integer systemId);

    @Operation(summary = "محاسبه لیست مستمری بر اساس حروف الفبا")
    ApiResponse<PagedResult<CalculatePaymentByAlphabetResult>> calculatePaymentsByAlphabet(@Valid @RequestBody CreatePensionPaymentListRequest createPensionPaymentListRequest, @PathVariable Integer systemId);

    @Operation(summary = "محاسبه لیست مستمری شامل جمع و تعدا")
    ApiResponse<CreatePaymentListResult> calculatePayments(@Valid @RequestBody CreatePensionPaymentListRequest createPensionPaymentListRequest, @PathVariable Integer systemId);
    @Operation(summary = " لیست اقلام مستمری نتایج محاسبه شده")
    ApiResponse<PagedResult<PensionPaymentResult>> getPayments(@Valid @RequestBody CreatePensionPaymentListRequest createPensionPaymentListRequest,
                                                               @PathVariable Integer systemId,
                                                               @ModelAttribute PagedRequest request);
}