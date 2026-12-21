package ir.tamin.finance.payment.dto.rejectedpayment;

import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.enums.RejectType;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class TempRejectedPensionPaymentGetAllResult extends TempRejectedPaymentGetAllResult {
    private String pensionerNumber;

    public TempRejectedPensionPaymentGetAllResult(Long id, Long paymentId, String insuranceNumber,
                                                  String branchName, Long amount, String accountNumber, LocalDateTime createdDate,
                                                  String bankCode, String bankTitle, String firstName, String lastName, String nationalCode,
                                                  String nationality, String referenceId, PaymentStatus paymentStatus, Long paymentGroupId,
                                                  RejectType rejectType, String description, Long totalCount, String pensionerNumber) {
        super(id, paymentId, insuranceNumber, branchName, amount, accountNumber, createdDate, bankCode, bankTitle, firstName,
                lastName, nationalCode, nationality, referenceId, paymentStatus, paymentGroupId, rejectType, description, totalCount);
        this.pensionerNumber = pensionerNumber;
    }


    public static PensionRejectedPaymentGetAllResult toRejectedPensionPaymentGetAllResult(TempRejectedPensionPaymentGetAllResult result) {

        return PensionRejectedPaymentGetAllResult.builder()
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
                .pensionerNumber(result.getPensionerNumber())
                .build();
    }
}