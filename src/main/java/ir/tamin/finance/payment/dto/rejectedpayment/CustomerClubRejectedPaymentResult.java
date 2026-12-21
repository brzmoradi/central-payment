package ir.tamin.finance.payment.dto.rejectedpayment;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CustomerClubRejectedPaymentResult extends RejectedPaymentResult {

    private String loanNumber;
    private String installmentNumber;
    private Integer applicationTypeCode;
    private String applicationTypeTitle;
    private String storeId;
    private String storeName;
    private String invoiceId;

}
