package ir.tamin.finance.payment.service.producer;

import ir.tamin.finance.payment.configuration.kfaka.KafkaProps;
import ir.tamin.finance.payment.dto.event.ReturnedPaymentEvent;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class MessageJsonProducer {

    private final KafkaTemplate<String, Object> kafkaJsonTemplate;
    private final KafkaProps KafkaProps;

    public MessageJsonProducer(@Qualifier("jsonKafkaTemplate") KafkaTemplate<String, Object> kafkaJsonTemplate, KafkaProps KafkaProps) {
        this.KafkaProps = KafkaProps;
        this.kafkaJsonTemplate = kafkaJsonTemplate;
    }

    public void sendToInternalSystem(ReturnedPaymentEvent event) {
        kafkaJsonTemplate.send(KafkaProps.getInternalSystemTopic(), event.paymentId().toString(), event);
    }

    public void sendToOriginSystem(ReturnedPaymentEvent event) {
        kafkaJsonTemplate.send(KafkaProps.getOriginSystemTopic(), event.paymentId().toString(), event);
    }

}
