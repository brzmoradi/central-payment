package ir.tamin.finance.payment.service.abstraction;

import ir.tamin.finance.payment.dto.rejectedpayment.CreateRejectedPaymentResult;

public interface OriginSystemPaymentRejectAbstractService {
    CreateRejectedPaymentResult rejectedFromOriginSystem(String referenceId, String systemCode, String description);
}
