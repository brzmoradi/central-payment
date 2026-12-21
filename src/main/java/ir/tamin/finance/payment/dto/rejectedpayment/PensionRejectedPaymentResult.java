package ir.tamin.finance.payment.dto.rejectedpayment;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Setter
@Getter
public class PensionRejectedPaymentResult extends RejectedPaymentResult {
    private String pensionerNumber;
}
