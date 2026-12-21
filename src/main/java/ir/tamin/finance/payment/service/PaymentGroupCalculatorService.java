package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.dto.payment.calculate.PaymentGroupCalculatorResult;
import ir.tamin.finance.payment.dto.payment.group.CalculatePaymentGroupStatusesDTO;

public interface PaymentGroupCalculatorService {

    PaymentGroupCalculatorResult calculatePaymentGroup(Long paymentGroupId, CalculatePaymentGroupStatusesDTO calculatePaymentGroupStatusesDTO);
    PaymentGroupCalculatorResult calculatePaymentGroup(Long paymentGroupId);

}
