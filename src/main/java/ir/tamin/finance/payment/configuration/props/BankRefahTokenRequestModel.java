package ir.tamin.finance.payment.configuration.props;

import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "bank.refah.token")
public class BankRefahTokenRequestModel {

    private String url;
    private String username;
    private String password;
    @Value("software-client-id")
    private String SoftwareClientID;

    @Value("software-client-secret")
    private String SoftwareClientSecret;
}
