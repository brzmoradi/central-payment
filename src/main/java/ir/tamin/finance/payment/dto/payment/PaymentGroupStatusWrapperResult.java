package ir.tamin.finance.payment.dto.payment;

import ir.tamin.finance.payment.enums.PaymentGroupStatus;

public record PaymentGroupStatusWrapperResult(PaymentGroupStatus code, String title) {
}
