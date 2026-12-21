package ir.tamin.finance.payment.dto.rejectedpayment;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Setter
@Getter
@SuperBuilder
public class PensionRejectedPaymentGetAllResult extends RejectedPaymentGetAllResult {
    private String pensionerNumber;

}
