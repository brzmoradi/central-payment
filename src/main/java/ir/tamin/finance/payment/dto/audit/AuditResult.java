package ir.tamin.finance.payment.dto.audit;

import java.time.LocalDateTime;

public record AuditResult<E>(E entry,
                             String changedBy,
                             LocalDateTime changedAt,
                             String changeType,
                             Number revision) {
}
