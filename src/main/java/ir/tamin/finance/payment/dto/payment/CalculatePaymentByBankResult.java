package ir.tamin.finance.payment.dto.payment;

import ir.tamin.finance.payment.dto.bank.BankResult;
import ir.tamin.finance.payment.dto.createlist.CreatePaymentListResult;

public record CalculatePaymentByBankResult(CreatePaymentListResult calculatedPayment,
                                           BankResult bank) {
}
