package ir.tamin.finance.payment.dto.payment;

import ir.tamin.finance.payment.dto.alphabet.AlphabetResult;
import ir.tamin.finance.payment.dto.createlist.CreatePaymentListResult;

public record CalculatePaymentByAlphabetResult(CreatePaymentListResult calculatedPayment,
                                               AlphabetResult alphabet) {
}
