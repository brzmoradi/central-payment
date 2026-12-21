package ir.tamin.finance.payment.dto.systemtype.paymentmode;

import ir.tamin.finance.payment.dto.payment.PaymentModeResult;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeResult;
import ir.tamin.finance.payment.enums.PaymentMode;

import java.time.LocalDateTime;

public record SystemTypePaymentModeResult(SystemTypeResult systemType, PaymentMode paymentModeEnum,
                                          PaymentModeResult paymentMode, Boolean isActive,
                                          LocalDateTime createdDate, String createdBy, LocalDateTime updatedDate,
                                          String updatedBy) {
}
