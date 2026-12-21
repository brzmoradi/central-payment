package ir.tamin.finance.payment.dto.payment.group;

import ir.tamin.finance.payment.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CalculatePaymentGroupStatusesDTO {
    private List<PaymentStatus> statusIn;
    private List<PaymentStatus> statusNotIn;
}
