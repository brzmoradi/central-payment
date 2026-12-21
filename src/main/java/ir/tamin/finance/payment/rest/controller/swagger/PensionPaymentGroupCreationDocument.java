package ir.tamin.finance.payment.rest.controller.swagger;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.rest.dto.payment.list.CreatePensionPaymentListRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Create Pension payment group")
public interface PensionPaymentGroupCreationDocument {

    @Operation(summary = "ایجاد لیست برای سیستم مستمری")
    ApiResponse<Void> createPensionPaymentGroup(@Valid @RequestBody CreatePensionPaymentListRequest createPensionPaymentListRequest, @PathVariable Integer systemId);

}
