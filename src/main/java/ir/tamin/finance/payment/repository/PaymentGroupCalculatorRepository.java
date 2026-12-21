package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.dto.PaymentGroupCalculatorDTO;
import ir.tamin.finance.payment.dto.payment.group.PaymentStatusSummaryDTO;
import ir.tamin.finance.payment.enums.PaymentStatus;

import java.util.List;
import java.util.Map;

public interface PaymentGroupCalculatorRepository {

    PaymentGroupCalculatorDTO calculatePaymentGroup(Long paymentGroupId, List<PaymentStatus> in, List<PaymentStatus> notIn);

    PaymentGroupCalculatorDTO calculatePaymentGroup(Long paymentGroupId);

    PaymentGroupCalculatorDTO calculatePaymentGroupVerified(Long paymentGroupId);

    PaymentGroupCalculatorDTO calculatePaymentGroupNotVerified(Long paymentGroupId);

    Map<PaymentStatus, PaymentStatusSummaryDTO> calculatePaymentLastStatusPaymentGroupDetailSummary(Long paymentGroupId);
}
