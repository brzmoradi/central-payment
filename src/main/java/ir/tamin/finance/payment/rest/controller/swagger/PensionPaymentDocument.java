package ir.tamin.finance.payment.rest.controller.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.dto.payment.PensionPaymentResult;
import ir.tamin.finance.payment.rest.dto.common.FileResponse;
import ir.tamin.finance.payment.rest.dto.payment.PensionPaymentRequest;
import ir.tamin.finance.payment.rest.dto.payment.list.CreatePensionPaymentListRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@Tag(name = "Pension payment group")
@SecurityRequirement(name = "bearerAuth")
public interface PensionPaymentDocument {

    @Operation(summary = "ایجاد پرداخت مستمری")
    ApiResponse<PensionPaymentResult> create(@RequestBody @Valid PensionPaymentRequest request);

    @Operation(summary = "بدست آوردن جزییات یک پرداختی ")
    ApiResponse<PensionPaymentResult> getById(@PathVariable Long id);

    @Operation(summary = "گزارش پرداخت های مستمری به تفکیک بانک و استان (pdf)")
    ApiResponse<FileResponse> generatePDFByBankAndProvince(@Valid @RequestBody CreatePensionPaymentListRequest createPensionPaymentListRequest);

    @Operation(summary = "گزارش پرداخت های مستمری به تفکیک بانک و شعبه (pdf)")
    ApiResponse<FileResponse> generatePDFByBankAndBranch(@Valid @RequestBody CreatePensionPaymentListRequest createPensionPaymentListRequest);

    @Operation(summary = "گزارش پرداخت های مستمری به تفکیک بانک و شعبه و حروف الفبا (pdf)")
    ApiResponse<FileResponse> generatePDFByBankAndBranchAndAlphabet(@Valid @RequestBody CreatePensionPaymentListRequest createPensionPaymentListRequest);

    @Operation(summary = "گزارش پرداخت های مستمری به تفکیک بانک و استان و حروف الفبا (pdf)")
    ApiResponse<FileResponse> generatePDFByBankAndProvinceAndAlphabet(@Valid @RequestBody CreatePensionPaymentListRequest createPensionPaymentListRequest);

    @Operation(summary = "گزارش پرداخت های مستمری به تفکیک ریز نفرات (pdf)")
    ApiResponse<FileResponse> generatePDFByPeople(@Valid @RequestBody CreatePensionPaymentListRequest createPensionPaymentListRequest);
}
