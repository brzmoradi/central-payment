package ir.tamin.finance.payment.dto.payment;

import ir.tamin.finance.payment.enums.PaymentStatus;

public record SetPaymentStateWithLastStatusCommand(Long paymentGroupId, PaymentStatus paymentStatus,
                                                   PaymentStatus lastStatus, String description) {
}
