package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.dto.payment.PaymentReferencedCommand;
import ir.tamin.finance.payment.entity.ReferencedPaymentEntity;

public interface PaymentValidatorService {
    ReferencedPaymentEntity getAndValidateReferenced(PaymentReferencedCommand paymentCommand);
}
