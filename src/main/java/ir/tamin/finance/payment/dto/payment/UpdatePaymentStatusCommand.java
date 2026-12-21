package ir.tamin.finance.payment.dto.payment;

import ir.tamin.finance.payment.enums.PaymentStatus;

public record UpdatePaymentStatusCommand(Long paymentGroupId, PaymentStatus paymentStatus, String description) {
}
