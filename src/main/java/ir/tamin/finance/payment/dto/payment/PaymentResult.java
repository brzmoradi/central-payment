package ir.tamin.finance.payment.dto.payment;

import ir.tamin.finance.payment.dto.alphabet.AlphabetResult;
import ir.tamin.finance.payment.dto.bank.BankResult;
import ir.tamin.finance.payment.dto.branch.BranchGetAllResult;
import ir.tamin.finance.payment.dto.subsystemtype.SubSystemTypeResult;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeResult;
import ir.tamin.finance.payment.enums.PaymentStatus;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
public class PaymentResult extends CreatedResult {
    private Long id;
    private PaymentStatus lastStatusEnum;
    private PaymentStatusWrapperResult lastStatus;
    private Long amount;
    private String firstName;
    private String lastName;
    private BranchGetAllResult branch;
    private String insuranceNumber;
    private String nationalCode;
    private String accountNumber;
    private String accountType;
    private String accountCode;
    private String referenceId;
    private NationalityResult nationality;
    private AlphabetResult alphabet;
    private String referenceDoc;
    private LocalDateTime referenceTime;
    private Long effectivePersianDate;
    private BankResult bank;
    private SystemTypeResult system;
    private SubSystemTypeResult subSystem;
    private Long periodPersianMonthDate;
    private Long calculateStartPersianDate;
    private Long calculateEndPersianDate;
    private Long paymentGroupId;
}
