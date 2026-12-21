package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.dto.payment.CalculatePaymentGroupForPaymentFileDTO;

public interface CalculatePaymentGroupForPaymentFileRepository {

    CalculatePaymentGroupForPaymentFileDTO calculatePaymentGroupForPaymentFile(Long paymentGroupId, Integer systemTypeId);

}
