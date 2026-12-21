package ir.tamin.finance.payment.configuration.props;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "paged")
public class PagedProperties {
    private Integer maxLimit;
    private Integer defaultLimit;
}
