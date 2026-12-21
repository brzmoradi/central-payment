package ir.tamin.finance.payment.dto.bank.rejected;

import ir.tamin.finance.payment.enums.RejectReasonType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class  BankRejectedReasonPaymentCommand {
    private RejectReasonType rejectReasonType;
    private Long paymentId;
}
