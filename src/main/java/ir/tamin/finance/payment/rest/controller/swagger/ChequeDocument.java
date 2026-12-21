package ir.tamin.finance.payment.rest.controller.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.dto.payment.ChequeResult;
import ir.tamin.finance.payment.rest.dto.payment.cheque.CreateChequeRequest;
import ir.tamin.finance.payment.rest.dto.payment.cheque.UpdateChequeRequest;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@SecurityRequirement(name = "bearerAuth")
@Tag(name = "issuing cheque")
public interface ChequeDocument {

    @Operation(summary = "صدور چک")
    ApiResponse<ChequeResult> createCheque(@PathVariable Long groupId, @RequestBody CreateChequeRequest request);

    @Operation(summary = "ویرایش چک")
    ApiResponse<ChequeResult> updateCheque(@PathVariable Long groupId, @RequestBody UpdateChequeRequest request);

    @Operation(summary = "حذف چک")
    ApiResponse<ChequeResult> deleteCheque(@PathVariable Long groupId);
}
