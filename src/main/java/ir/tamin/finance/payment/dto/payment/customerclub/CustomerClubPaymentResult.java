package ir.tamin.finance.payment.dto.payment.customerclub;

import ir.tamin.finance.payment.dto.customerclub.applicationtype.CustomerClubApplicationTypeResult;
import ir.tamin.finance.payment.dto.payment.PaymentResult;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = false)
public class CustomerClubPaymentResult extends PaymentResult {
    private CustomerClubApplicationTypeResult applicationType;
    private String loanNumber;
    private String installmentNumber;
    private String storeId;
    private String storeName;
    private String invoiceId;
    private LocalDateTime invoiceDate;
    private Integer invoicePersianDate;
}
