package ir.tamin.finance.payment.dto.returnedpayment;

import ir.tamin.finance.payment.enums.PublishStatus;
import ir.tamin.finance.payment.enums.ReturnType;

public record ReturnedPaymentResult(Long id, Long paymentId, Long paymentGroupDetailId, ReturnType returnType,
                                    PublishStatus publishStatus, String description) {
}
