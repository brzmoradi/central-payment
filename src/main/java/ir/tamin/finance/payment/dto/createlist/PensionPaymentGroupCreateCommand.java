package ir.tamin.finance.payment.dto.createlist;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class PensionPaymentGroupCreateCommand extends PaymentGroupCreateCommand {
    private Boolean coworker;
    private Integer postponeStartPaymentPersianMonthDate;
    private Integer postponeEndPaymentPersianMonthDate;
}
