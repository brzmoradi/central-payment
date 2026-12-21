package ir.tamin.finance.payment.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.AuditorAware;

import java.util.Optional;

@org.springframework.boot.test.context.TestConfiguration
public class configurationsTest {
    @Bean
    public AuditorAware<String> auditorAware() {
        return () -> Optional.of("test-user");
    }
}
