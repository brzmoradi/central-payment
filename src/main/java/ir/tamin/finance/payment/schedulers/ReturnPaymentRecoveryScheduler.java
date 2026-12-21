package ir.tamin.finance.payment.schedulers;

import ir.tamin.finance.payment.service.returnpayment.ReturnPaymentRecoveryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class ReturnPaymentRecoveryScheduler {

    private final ReturnPaymentRecoveryService recoveryService;

    @Scheduled(
            fixedDelayString =
                    "${outbox.return-payment.recovery-delay:600000}"
    )
    public void recover() {

        Integer effectiveHeadCount = recoveryService.recoverStuckHeads();

        if (effectiveHeadCount != 0) {
            log.info("Stuck heads recovered: {}", effectiveHeadCount);
        }

        Integer effectiveDetailCount = recoveryService.recoverStuckDetails();

        if (effectiveDetailCount != 0) {
            log.info("Stuck details recovered: {}", effectiveDetailCount);
        }

    }


}
