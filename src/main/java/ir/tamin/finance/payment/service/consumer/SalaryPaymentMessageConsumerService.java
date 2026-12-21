package ir.tamin.finance.payment.service.consumer;

import ir.tamin.finance.payment.constant.MessageTopics;
import ir.tamin.finance.payment.proto.salary.SalaryPayment;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class SalaryPaymentMessageConsumerService {

    @KafkaListener(topics = MessageTopics.SALARY_PAYMENT,
            groupId = "${kafka.customer.group.id:central-payment}",
            containerFactory = "salaryPaymentListenerFactory")
    public void consume(SalaryPayment clubPayment) {
        log.info("consume salary message: " + clubPayment);
    }

}
