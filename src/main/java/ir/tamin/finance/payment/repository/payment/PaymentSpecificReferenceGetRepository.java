package ir.tamin.finance.payment.repository.payment;

import ir.tamin.finance.payment.dto.payment.PaymentSpecificDTO;

public interface PaymentSpecificReferenceGetRepository {
    PaymentSpecificDTO getPaymentSpecificByReferenceIdAndSystemTypeId(String referenceId, Integer systemTypeId);
}
