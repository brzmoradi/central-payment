package ir.tamin.finance.payment.dto.payment;

import lombok.Data;

@Data
public class PaymentReferencedCommand {
    private String bankCode;
    private String systemCode;
    private String subSystemCode;
    private String branchCode;
}
