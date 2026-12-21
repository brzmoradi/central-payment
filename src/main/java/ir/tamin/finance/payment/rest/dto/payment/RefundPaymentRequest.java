package ir.tamin.finance.payment.rest.dto.payment;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class RefundPaymentRequest extends PaymentRequest {
    @NotNull(message = "payment.input.refund.type.not.be.empty")
    private String refundType;
    private String ssn;
}
