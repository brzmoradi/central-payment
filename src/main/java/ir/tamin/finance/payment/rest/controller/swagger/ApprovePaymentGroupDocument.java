package ir.tamin.finance.payment.rest.controller.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.rest.dto.payment.ApprovedPaidDescriptionRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@SecurityRequirement(name = "bearerAuth")
@Tag(name = "APPROVE PAYMENT GROUP")
public interface ApprovePaymentGroupDocument {
    @Operation(summary = "تایید پرداخت")
    ApiResponse<String> approvePaymentGroup(@PathVariable Long groupId, @RequestBody @Valid ApprovedPaidDescriptionRequest request);
}
