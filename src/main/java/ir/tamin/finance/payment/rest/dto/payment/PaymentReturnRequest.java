package ir.tamin.finance.payment.rest.dto.payment;

import ir.tamin.finance.payment.enums.ReturnType;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class PaymentReturnRequest {
    @NotNull(message = "payment.return.request.payment.id.not.null")
    private Long paymentId;

    @NotNull(message = "payment.return.request.return.type.not.null")
    private ReturnType returnType;

    private String description;
}
