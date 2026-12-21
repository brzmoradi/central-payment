package ir.tamin.finance.payment.rest.controller.swagger;

import io.swagger.v3.oas.annotations.Operation;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.file.CreateFileStorageResult;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;

import java.io.IOException;

public interface FileStorageDocument {

    @Operation(summary = "حذف فایل با شناسه")
    ApiResponse<?> delete(@PathVariable Long id) throws IOException;

    @Operation(summary = "دریافت مشخصات فایل با شناسه")
    ApiResponse<CreateFileStorageResult> get(@PathVariable Long id) throws IOException;

    @Operation(summary = "گرفتن لیست فایل های کنترلی یک گروه با شناسه گروه")
    ApiResponse<PagedResult<CreateFileStorageResult>> getControlFileByGroupId(@PathVariable Long groupId);

    @Operation(summary = "گرفتن لیست فایل پرداخت یک گروه با شناسه گروه")
    ApiResponse<PagedResult<CreateFileStorageResult>> getPaymentFileByGroupId(@PathVariable Long groupId);

    @Operation(summary = "دانلود فایل با شناسه فایل")
    ResponseEntity<InputStreamResource> downloadFile(@PathVariable Long id);
}
