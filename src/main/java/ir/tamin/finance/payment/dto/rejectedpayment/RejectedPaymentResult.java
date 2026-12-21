package ir.tamin.finance.payment.dto.rejectedpayment;

import ir.tamin.finance.payment.dto.RejectPhaseResult;
import ir.tamin.finance.payment.dto.RejectedReasonTypeResult;
import ir.tamin.finance.payment.dto.RejectionStatusResult;
import ir.tamin.finance.payment.dto.payment.NationalityResult;
import ir.tamin.finance.payment.dto.payment.RejectTypeResult;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class RejectedPaymentResult {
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
    private NationalityResult nationality;
    private String referenceId;
    private Long paymentGroupId;
    private RejectTypeResult rejectType;
    private RejectedReasonTypeResult rejectReasonType;
    private RejectPhaseResult paymentGroupStatusChequePhase;
    private String description;
    private RejectionStatusResult rejectStatus;
}
