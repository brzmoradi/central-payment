package ir.tamin.finance.payment.rest.controller.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.PaymentResult;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupResult;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupStatesResult;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.dto.common.FileResponse;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

@Tag(name = "Payment group")
@SecurityRequirement(name = "bearerAuth")
public interface PaymentGroupDocument {

    @Operation(summary = "گزارش لیست های ایجاد شده به تفکیک بانک (pdf)")
    ApiResponse<FileResponse> generatePDFBySearchBankBased(@ModelAttribute PagedRequest request) throws Exception;

    @Operation(summary = "گزارش لیست های ایجاد شده به تفکیک بنیاد شهید (pdf)")
    ApiResponse<FileResponse> generatePDFBySearchMartyrFoundationBased(@ModelAttribute PagedRequest request) throws Exception;

    @Operation(summary = "بدست آوردن جزییات یک لیست")
    ApiResponse<PaymentGroupResult> getPaymentGroup(@PathVariable Long id);

    @Operation(summary = "حذف یک پرداختی از یک لیست")
    ApiResponse<PaymentResult> removePayment(@PathVariable Long paymentGroupId, @PathVariable Long paymentId);
}
