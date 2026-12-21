package ir.tamin.finance.payment.dto.rejectedpayment;

import ir.tamin.finance.payment.enums.PaymentGroupStatus;
import ir.tamin.finance.payment.enums.RejectReasonType;
import ir.tamin.finance.payment.enums.RejectType;
import ir.tamin.finance.payment.enums.RejectionStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class RejectedPaymentDTO {
    private Long id;
    private Long paymentId;
    private String insuranceNumber;
    private String branchName;
    private String branchCode;
    private Long amount;
    private String accountNumber;
    private LocalDateTime createdDate;
    private String createdBy;
    private String bankCode;
    private String bankTitle;
    private String firstName;
    private String lastName;
    private String nationalCode;
    private String nationality;
    private String referenceId;
    private Long paymentGroupId;
    private RejectType rejectType;
    private RejectReasonType rejectReasonType;
    private PaymentGroupStatus paymentGroupStatus;
    private String description;
    private RejectionStatus rejectStatus;
}
