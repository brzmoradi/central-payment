package ir.tamin.finance.payment.dto.payment;

import lombok.Builder;

@Builder
public record PaymentBranchResult(String branchCode, String branchName, Long paymentCount, Long paymentSum) {
}
