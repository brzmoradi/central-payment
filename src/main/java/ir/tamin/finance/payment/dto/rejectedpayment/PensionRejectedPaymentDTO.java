package ir.tamin.finance.payment.dto.rejectedpayment;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class PensionRejectedPaymentDTO extends RejectedPaymentDTO {
    private String pensionerNumber;
}
