package ir.tamin.finance.payment.dto.payment.group;

import java.time.LocalDateTime;

public record PaymentGroupStatesResult(Long id, Long paymentGroupId, String status, String description,
                                       String createdBy, LocalDateTime createdDate) {
}
