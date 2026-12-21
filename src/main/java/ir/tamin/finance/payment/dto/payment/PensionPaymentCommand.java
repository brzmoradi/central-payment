package ir.tamin.finance.payment.dto.payment;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
public class PensionPaymentCommand extends PaymentCommand {
    private boolean coworker;
    private String pensionerNumber;
    private Long postponePaymentPersianMonthDate;

    private String pensionConfirmUser;
    private LocalDateTime pensionConfirmDate;

    private String financialConfirmUser;
    private LocalDateTime financialConfirmDate;

    private String branchManagerConfirmUser;
    private LocalDateTime branchManagerConfirmDate;
}
