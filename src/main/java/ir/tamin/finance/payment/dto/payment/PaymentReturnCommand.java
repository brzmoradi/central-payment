package ir.tamin.finance.payment.dto.payment;

import ir.tamin.finance.payment.enums.ReturnType;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class PaymentReturnCommand {
    private Long paymentId;
    private ReturnType returnType;
    private String description;
}
