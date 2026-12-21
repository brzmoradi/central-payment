package ir.tamin.finance.payment.dto.payment;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentCalculationResult extends BasePaymentCalculationDTO {
    private final String bankName;
    private final String customField;

    public PaymentCalculationResult(Long count, Long sum, String bankName, String customField) {
        super(count, sum);
        this.bankName = bankName;
        this.customField = customField;
    }
}
