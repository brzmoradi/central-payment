package ir.tamin.finance.payment.dto.rejectedpayment;

import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.enums.RejectType;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@RequiredArgsConstructor
public class TempRejectedPaymentGetAllResult {
    private final Long id;
    private final Long paymentId;
    private final String insuranceNumber;
    private final String branchName;
    private final Long amount;
    private final String accountNumber;
    private final LocalDateTime createdDate;
    private final String bankCode;
    private final String bankTitle;
    private final String firstName;
    private final String lastName;
    private final String nationalCode;
    private final String nationality;
    private final String referenceId;
    private final PaymentStatus paymentStatus;
    private final Long paymentGroupId;
    private final RejectType rejectType;
    private final String description;
    private final Long totalCount;

    public static RejectedPaymentGetAllResult toRejectedPaymentGetAllResult(TempRejectedPaymentGetAllResult result) {

        return RejectedPaymentGetAllResult.builder()
                .id(result.getId())
                .paymentId(result.getPaymentId())
                .insuranceNumber(result.getInsuranceNumber())
                .branchName(result.getBranchName())
                .amount(result.getAmount())
                .accountNumber(result.getAccountNumber())
                .createdDate(result.getCreatedDate())
                .bankCode(result.getBankCode())
                .bankTitle(result.getBankTitle())
                .firstName(result.getFirstName())
                .lastName(result.getLastName())
                .nationalCode(result.getNationalCode())
                .nationality(result.getNationality())
                .referenceId(result.getReferenceId())
                .paymentStatus(result.getPaymentStatus())
                .paymentGroupId(result.getPaymentGroupId())
                .rejectType(result.getRejectType())
                .description(result.getDescription())
                .build();
    }
}
