package ir.tamin.finance.payment.dto.payment;

import lombok.Builder;

@Builder
public record PaymentPdfReportResult(String code, String name, Long count, Long sum) {
}
