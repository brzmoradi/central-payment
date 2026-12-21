package ir.tamin.finance.payment.service.abstraction.paymentgroup;

import ir.tamin.finance.payment.dto.payment.PaymentResult;

public interface PaymentGroupRemovePaymentAbstractService {

    PaymentResult removePaymentFromPaymentGroupWithCalculateFromInit(Long paymentId, Long paymentGroupId);

}
