package ir.tamin.finance.payment.dto.payment;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class RefundPaymentCommand extends PaymentCommand {
    private String refundType;
    private String ssn;
}
