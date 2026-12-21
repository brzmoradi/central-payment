package ir.tamin.finance.payment.dto.payment;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
public class PaymentCommand extends PaymentReferencedCommand {
    private Long amount;
    private String firstName;
    private String lastName;
    private String branchCode;
    private String insuranceNumber;
    private String nationalCode;
    private String accountNumber;
    private String accountCode;
    private String referenceId;
    private LocalDateTime referenceTime;
    private String referenceDoc;
    private Integer effectivePersianDate;
    private String nationality;
    private Long calculateStartPersianDate;
    private Long calculateEndPersianDate;
    private Integer paymentSource;
    private Integer periodPersianMonthDate;
}
