package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.dto.PaymentGroupCalculatorDTO;
import ir.tamin.finance.payment.dto.payment.calculate.PaymentGroupCalculatorResult;
import ir.tamin.finance.payment.dto.payment.group.CalculatePaymentGroupStatusesDTO;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.mapper.PaymentGroupCalculatorMapper;
import ir.tamin.finance.payment.repository.PaymentGroupCalculatorRepository;
import ir.tamin.finance.payment.service.PaymentGroupCalculatorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class PaymentGroupCalculatorServiceImpl implements PaymentGroupCalculatorService {

    private final PaymentGroupCalculatorRepository paymentGroupCalculatorRepository;

    private final PaymentGroupCalculatorMapper paymentGroupCalculatorMapper;

    @Override
    public PaymentGroupCalculatorResult calculatePaymentGroup(Long paymentGroupId, CalculatePaymentGroupStatusesDTO calculatePaymentGroupStatusesDTO) {
        List<PaymentStatus> statusIn = null;
        List<PaymentStatus> statusNotIn = null;

        if (calculatePaymentGroupStatusesDTO != null) {
            statusIn = calculatePaymentGroupStatusesDTO.getStatusIn();
            statusNotIn = calculatePaymentGroupStatusesDTO.getStatusNotIn();
        }
        var paymentGroupCalculatorDTO = paymentGroupCalculatorRepository.calculatePaymentGroup(paymentGroupId, statusIn, statusNotIn);
        return paymentGroupCalculatorMapper.toResult(paymentGroupCalculatorDTO);
    }

    @Override
    public PaymentGroupCalculatorResult calculatePaymentGroup(Long paymentGroupId) {
        PaymentGroupCalculatorDTO paymentGroupCalculatorDTO = paymentGroupCalculatorRepository.calculatePaymentGroup(paymentGroupId);
        return paymentGroupCalculatorMapper.toResult(paymentGroupCalculatorDTO);
    }
}
