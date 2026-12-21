package ir.tamin.finance.payment.dto.rejectedpayment;

import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.enums.RejectType;
import lombok.Getter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Getter
@SuperBuilder
public class RejectedPaymentGetAllResult {
    private Long id;
    private Long paymentId;
    private String insuranceNumber;
    private String branchName;
    private Long amount;
    private String accountNumber;
    private LocalDateTime createdDate;
    private String bankCode;
    private String bankTitle;
    private String firstName;
    private String lastName;
    private String nationalCode;
    private String nationality;
    private String referenceId;
    private PaymentStatus paymentStatus;
    private Long paymentGroupId;
    private RejectType rejectType;
    private String description;
}
