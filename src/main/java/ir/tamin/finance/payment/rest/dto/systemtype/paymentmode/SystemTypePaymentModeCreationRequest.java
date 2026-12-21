package ir.tamin.finance.payment.rest.dto.systemtype.paymentmode;

import ir.tamin.finance.payment.enums.PaymentMode;
import jakarta.validation.constraints.NotNull;

public record SystemTypePaymentModeCreationRequest(
        @NotNull(message = "payment.mode.system.type.id.required") Integer systemTypeId,
        @NotNull(message = "payment.mode.system.type.payment.mode.required") PaymentMode paymentMode) {
}
