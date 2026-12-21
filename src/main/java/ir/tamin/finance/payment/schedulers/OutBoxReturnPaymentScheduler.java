package ir.tamin.finance.payment.schedulers;

import ir.tamin.finance.payment.service.returnpayment.ReturnPaymentOutboxProcessorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class OutBoxReturnPaymentScheduler {

    private final ReturnPaymentOutboxProcessorService recoveryService;

//    @Scheduled(fixedDelay = 10000)
    public void processOutboxReturnPayment() {
        log.info("Start processing outbox return payments");
//        recoveryService.process();
        log.info("end processing outbox return payments");
    }

}
