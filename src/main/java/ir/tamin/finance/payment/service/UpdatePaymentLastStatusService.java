package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.enums.PaymentStatus;

public interface UpdatePaymentLastStatusService {
    long updateLastStatusNative(Long groupId, PaymentStatus lastStatus, PaymentStatus status);
}
