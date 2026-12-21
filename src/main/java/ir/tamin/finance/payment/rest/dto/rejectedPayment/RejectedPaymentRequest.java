package ir.tamin.finance.payment.rest.dto.rejectedPayment;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record RejectedPaymentRequest(@NotNull @NotEmpty List<Long> rejectedPaymentIds) {
}
