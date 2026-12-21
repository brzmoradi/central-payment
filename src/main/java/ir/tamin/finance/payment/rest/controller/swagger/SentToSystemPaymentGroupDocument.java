package ir.tamin.finance.payment.rest.controller.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import ir.tamin.finance.payment.domain.ApiResponse;
import org.springframework.web.bind.annotation.PathVariable;

@SecurityRequirement(name = "bearerAuth")
@Tag(name = "SENT TO SYSTEM PAYMENT GROUP")
public interface SentToSystemPaymentGroupDocument {
    @Operation(summary = "فرستادن گروه پرداخت به سیستم GL")
    ApiResponse<String> sentToSystem(@PathVariable Long groupId);
}
