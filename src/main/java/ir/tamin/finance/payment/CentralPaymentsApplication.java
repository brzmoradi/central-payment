package ir.tamin.finance.payment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@ComponentScan(
        basePackages = {
                "ir.tamin.finance.payment",
                "ir.tamin.springframework.logging",
                "ir.tamin.springframework.security"
        }
)
@ConfigurationPropertiesScan
@EnableScheduling
public class CentralPaymentsApplication {
    public static void main(String[] args) {
        SpringApplication.run(CentralPaymentsApplication.class, args);
    }
}
