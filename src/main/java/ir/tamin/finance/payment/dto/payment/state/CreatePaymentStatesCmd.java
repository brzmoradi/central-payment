package ir.tamin.finance.payment.dto.payment.state;

import ir.tamin.finance.payment.enums.PaymentStatus;

public record CreatePaymentStatesCmd(Long paymentId , PaymentStatus status , String description) {
}
