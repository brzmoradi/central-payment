package ir.tamin.finance.payment.dto.payment;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper=false)
public class PensionPaymentResult extends PaymentResult{
    private Boolean coworker;
    private String pensionerNumber;
    private Long postponePaymentPersianMonthDate;

    private String pensionConfirmUser;
    private LocalDateTime pensionConfirmDate;

    private String financialConfirmUser;
    private LocalDateTime financialConfirmDate;

    private String branchManagerConfirmUser;
    private LocalDateTime branchManagerConfirmDate;
}
