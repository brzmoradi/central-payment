package ir.tamin.finance.payment.dto.systemtype.paymentmode;

import ir.tamin.finance.payment.enums.PaymentMode;

public record SystemTypePaymentModeCreationCommand(Integer systemTypeId, PaymentMode paymentMode) {
}
