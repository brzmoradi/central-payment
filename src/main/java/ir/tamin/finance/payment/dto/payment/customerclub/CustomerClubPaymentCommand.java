package ir.tamin.finance.payment.dto.payment.customerclub;

import ir.tamin.finance.payment.dto.payment.PaymentCommand;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
public class CustomerClubPaymentCommand extends PaymentCommand {
    private String loanNumber;
    private String installmentNumber;
    private Integer applicationType;
    private String storeId;
    private String storeName;
    private String invoiceId;
    private LocalDateTime invoiceDate;
    private Integer invoicePersianDate;
}
