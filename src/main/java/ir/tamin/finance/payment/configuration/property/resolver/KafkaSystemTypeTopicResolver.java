package ir.tamin.finance.payment.configuration.property.resolver;

import ir.tamin.finance.payment.configuration.kafka.KafkaPaymentTopicProperties;
import ir.tamin.finance.payment.enums.ReturnType;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class KafkaSystemTypeTopicResolver {

    private final KafkaPaymentTopicProperties properties;

    public String resolve(SystemTypeEnum systemType, ReturnType returnType) {

        return Optional.ofNullable(properties.topics().get(systemType.name()))
                .map(topics -> topics.get(returnType.name()))
                .orElseThrow(() -> new IllegalArgumentException(
                        "No Kafka topic configured for systemType=%s, returnType=%s"
                                .formatted(systemType.name(), returnType.name())
                ));
    }

}
