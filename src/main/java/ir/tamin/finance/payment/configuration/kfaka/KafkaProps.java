package ir.tamin.finance.payment.configuration.kfaka;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "kafka")
public class KafkaProps {
    private String internalSystemTopic;
    private String originSystemTopic;

}
