package ir.tamin.finance.payment.dto.bank;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class ExecuteBankRejectedPaymentInitStateCommand extends QueryBankRejectedPaymentInitStateCommand {
    private String rejectedReasonType;
    private String description;
}
