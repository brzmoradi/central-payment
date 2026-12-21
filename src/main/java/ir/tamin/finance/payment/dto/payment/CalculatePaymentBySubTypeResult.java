package ir.tamin.finance.payment.dto.payment;

import ir.tamin.finance.payment.dto.createlist.CreatePaymentListResult;
import ir.tamin.finance.payment.dto.subsystemtype.SubSystemTypeResult;

public record CalculatePaymentBySubTypeResult(CreatePaymentListResult calculatedPayment,
                                              SubSystemTypeResult systemSubType) {
}
