package ir.tamin.finance.payment.dto.payment;

public record TempPaymentProvinceResult(String managementCode, String provinceName, Long paymentCount, Long totalAmount,
                                        Long totalCount) {
    public static PaymentProvinceResult toPaymentProvinceResult(TempPaymentProvinceResult result) {
        return PaymentProvinceResult.builder()
                .managementCode(result.managementCode)
                .provinceName(result.provinceName())
                .paymentCount(result.paymentCount)
                .totalAmount(result.totalAmount())
                .build();
    }
}
