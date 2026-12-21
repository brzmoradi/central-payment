package ir.tamin.finance.payment.rest.controller.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.file.type.FileTypeResult;

@SecurityRequirement(name = "bearerAuth")
@Tag(name = "File Type")
public interface FileTypeDocument {
    @Operation(summary = "گرفتن لیست انواع فایل کنترلی")

    ApiResponse<PagedResult<FileTypeResult>> getAllControlTypes();

    @Operation(summary = "گرفتن لیست انواع فایل پرداخت")
    ApiResponse<PagedResult<FileTypeResult>> getAllPaymentTypes();
}
