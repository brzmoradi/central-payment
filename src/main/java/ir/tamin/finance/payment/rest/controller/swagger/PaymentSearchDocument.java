package ir.tamin.finance.payment.rest.controller.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.PaymentBranchResult;
import ir.tamin.finance.payment.dto.payment.PaymentProvinceResult;
import ir.tamin.finance.payment.dto.payment.PaymentResult;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.dto.common.FileResponse;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

@Tag(name = "Payment search")
@SecurityRequirement(name = "bearerAuth")
public interface PaymentSearchDocument {

    @Operation(summary = "بدست آوردن همه پرداختی ها براساس شناسه دسته بندی")
    ApiResponse<PagedResult<PaymentResult>> getPayments(@PathVariable Long groupId, @ModelAttribute PagedRequest pagedRequest);

    @Operation(summary = "پیش نمایش گزارش پرداخت ها به تفکیک استان براساس سیستم تایپ")
    ApiResponse<PagedResult<PaymentProvinceResult>> searchProvincesPayments(@ModelAttribute PagedRequest pagedRequest);

    @Operation(summary = "گزارش پرداخت ها به تفکیک استان براساس سیستم تایپ(pdf)")
    ApiResponse<FileResponse> generatePDFBySearchProvincesPayments(@ModelAttribute PagedRequest pagedRequest) throws Exception;

    @Operation(summary = "پیش نمایش گزارش پرداخت ها به تفکیک شعبه براساس سیستم تایپ")
    ApiResponse<PagedResult<PaymentBranchResult>> searchBranchesPayments(@ModelAttribute PagedRequest pagedRequest);

    @Operation(summary = "گزارش پرداخت ها به تفکیک شعبه براساس سیستم تایپ(pdf)")
    ApiResponse<FileResponse> generatePDFBySearchBranchesPayments(@ModelAttribute PagedRequest pagedRequest) throws Exception;
}
