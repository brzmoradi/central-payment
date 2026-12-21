package ir.tamin.finance.payment.rest.controller.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.rest.dto.VerifiedSystemPaymentGroupDescriptionRequest;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@SecurityRequirement(name = "bearerAuth")
@Tag(name = "VERIFIED SYSTEM PAYMENT GROUP", description = "this is mock api for verified system payment group")
public interface VerifiedSystemPaymentGroupDocument {
    @Operation(summary = "تایید گروه پرداخت از سیستم GL")
    ApiResponse<String> verifiedSystem(@PathVariable Long groupId, @RequestBody VerifiedSystemPaymentGroupDescriptionRequest request);
}
