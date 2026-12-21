package ir.tamin.finance.payment.dto.payment;

import lombok.Builder;

@Builder
public record PaymentProvinceResult(String managementCode, String provinceName, Long paymentCount, Long totalAmount) {
}
