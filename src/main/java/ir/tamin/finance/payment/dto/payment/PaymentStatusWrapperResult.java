package ir.tamin.finance.payment.dto.payment;

import ir.tamin.finance.payment.enums.PaymentStatus;

public record PaymentStatusWrapperResult(PaymentStatus code, String title) {
}
