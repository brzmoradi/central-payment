package ir.tamin.finance.payment.dto.customerclub;

import ir.tamin.finance.payment.dto.createlist.PaymentGroupCreateCommand;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class CustomerClubPaymentGroupCreateCommand extends PaymentGroupCreateCommand {
    private Integer applicationType;
    private String storeId;
    private String firstName;
    private String lastName;
    private String nationalCode;
}
