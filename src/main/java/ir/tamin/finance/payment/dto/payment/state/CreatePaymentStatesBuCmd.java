package ir.tamin.finance.payment.dto.payment.state;

import ir.tamin.finance.payment.enums.PaymentStatus;

public record CreatePaymentStatesBuCmd(PaymentStatus status, String description, String createdBy) {
}
