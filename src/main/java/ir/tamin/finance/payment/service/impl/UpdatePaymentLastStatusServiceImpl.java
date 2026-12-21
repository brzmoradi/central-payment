package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.repository.PaymentRepository;
import ir.tamin.finance.payment.service.UpdatePaymentLastStatusService;
import ir.tamin.springframework.security.tokencontext.TokenContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;


@Service
@RequiredArgsConstructor
public class UpdatePaymentLastStatusServiceImpl implements UpdatePaymentLastStatusService {

    private final PaymentRepository paymentRepository;
    private final TokenContext tokenContext;

    public long updateLastStatusNative(Long groupId, PaymentStatus lastStatus, PaymentStatus status) {
        return paymentRepository.updateLastStatusNative(groupId, lastStatus.name(), status.name(), tokenContext.getCurrentUser() == null ? null : tokenContext.getCurrentUser().getName(), LocalDateTime.now());
    }
}
