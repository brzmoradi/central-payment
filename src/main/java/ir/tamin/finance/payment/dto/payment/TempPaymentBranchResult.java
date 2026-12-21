package ir.tamin.finance.payment.dto.payment;

public record TempPaymentBranchResult(String branchCode, String branchName, Long paymentCount, Long paymentSum,
                                      Long totalCount) {
    public static PaymentBranchResult toPaymentProvinceResult(TempPaymentBranchResult result) {
        return PaymentBranchResult.builder()
                .branchCode(result.branchCode)
                .branchName(result.branchName())
                .paymentCount(result.paymentCount)
                .paymentSum(result.paymentSum())
                .build();
    }
}
