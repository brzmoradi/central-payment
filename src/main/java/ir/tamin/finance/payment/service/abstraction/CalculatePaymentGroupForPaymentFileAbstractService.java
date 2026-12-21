package ir.tamin.finance.payment.service.abstraction;

import ir.tamin.finance.payment.dto.payment.CalculatePaymentGroupForPaymentFileResult;

public interface CalculatePaymentGroupForPaymentFileAbstractService {

    CalculatePaymentGroupForPaymentFileResult calculatePaymentGroupForPaymentFile(Long paymentGroupId);
}
