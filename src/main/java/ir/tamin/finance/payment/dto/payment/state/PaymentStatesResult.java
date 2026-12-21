package ir.tamin.finance.payment.dto.payment.state;

import ir.tamin.finance.payment.dto.payment.PaymentStatusWrapperResult;
import ir.tamin.finance.payment.enums.PaymentStatus;

import java.time.LocalDateTime;

public record PaymentStatesResult(Long id, PaymentStatus status, PaymentStatusWrapperResult statusResult,
                                  String description,
                                  Long paymentId,
                                  String createdBy, LocalDateTime createdDate) {
}
