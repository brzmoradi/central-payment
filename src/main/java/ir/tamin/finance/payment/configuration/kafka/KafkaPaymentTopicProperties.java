package ir.tamin.finance.payment.configuration.kafka;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Map;

@ConfigurationProperties(prefix = "central-pyment.kafka")
public record KafkaPaymentTopicProperties(Map<String, Map<String, String>> topics) {
}
