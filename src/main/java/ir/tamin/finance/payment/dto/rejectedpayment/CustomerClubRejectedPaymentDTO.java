package ir.tamin.finance.payment.dto.rejectedpayment;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class CustomerClubRejectedPaymentDTO extends RejectedPaymentDTO {
    private String loanNumber;
    private String installmentNumber;
    private Integer applicationTypeCode;
    private String applicationTypeTitle;
    private String storeId;
    private String storeName;
    private String invoiceId;

}
