package ir.tamin.finance.payment.rest.controller.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.bank.BankResult;
import ir.tamin.finance.payment.rest.controller.swagger.constant.DocumentConstant;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.dto.bank.BankRequest;
import ir.tamin.finance.payment.rest.dto.bank.UpdateBankFileHandleTypeRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Bank", description = DocumentConstant.BANK)
public interface BankDocument {
    @Operation(summary = "دریافت بانک با شناسه")
    ApiResponse<BankResult> get(@PathVariable Integer id);
    @Operation(summary = "دریافت بانک با کد")
    ApiResponse<BankResult> getByCode(@PathVariable String code);
    @Operation(summary = "اضافه کردن هندلر فایل به بانک")
    ApiResponse<BankResult> updateFileHandleType(@PathVariable Integer id,
                                                 @Valid @RequestBody UpdateBankFileHandleTypeRequest updateBankFileHandleTypeRequest);
    @Operation(summary = "ایجاد بانک")
    ApiResponse<BankResult> create(@RequestBody @Valid BankRequest request);
    @Operation(summary = "ویرایش بانک")
    ApiResponse<BankResult> update(@PathVariable Integer id, @RequestBody BankRequest request);
    @Operation(summary = "جستجوی بانک")
    ApiResponse<PagedResult<BankResult>> search(@ModelAttribute PagedRequest request);

}
