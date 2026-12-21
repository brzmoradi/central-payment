package ir.tamin.finance.payment.dto.returnedpayment;

import ir.tamin.finance.payment.enums.PublishStatus;
import ir.tamin.finance.payment.enums.ReturnType;

public record ReturnedPaymentCreationCommand(Long paymentId, Long paymentGroupId, ReturnType returnType,
                                             String description, PublishStatus publishStatus) {
}
