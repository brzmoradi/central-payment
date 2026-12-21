package ir.tamin.finance.payment.service.consumer;

import ir.tamin.finance.payment.constant.MessageTopics;
import ir.tamin.finance.payment.proto.pension.PensionPayment;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;


@Component
@Slf4j
@RequiredArgsConstructor
public class PensionPaymentMessageConsumerService {

    @KafkaListener(topics = MessageTopics.PENSION_PAYMENT,
            groupId = "${kafka.customer.group.id:central-payment}",
            containerFactory = "pensionPaymentListenerFactory")
    public void onCustomer(PensionPayment payment) {
        log.info("PROTO Customer -> id={}, email={}", payment.getReferenceId(), payment.getAccountNumber());
    }
}
