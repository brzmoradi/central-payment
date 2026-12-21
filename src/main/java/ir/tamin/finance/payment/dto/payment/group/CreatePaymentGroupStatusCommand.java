package ir.tamin.finance.payment.dto.payment.group;

import ir.tamin.finance.payment.enums.PaymentGroupStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreatePaymentGroupStatusCommand {
    private Long paymentGroupId;
    private PaymentGroupStatus status;
    private String description;
}
