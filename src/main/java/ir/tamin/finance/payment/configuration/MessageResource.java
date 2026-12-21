package ir.tamin.finance.payment.configuration;

import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;

import java.util.Locale;

@Configuration
public class MessageResource {

    private static final String FA = "fa";
    private static final String UTF_8 = "UTF-8";
    private static final String BASE_PATH = "classpath:/message/messages";


    @Bean
    public MessageSource messageSource() {
        var messageResource = new ReloadableResourceBundleMessageSource();
        messageResource.setBasename(BASE_PATH);
        messageResource.setDefaultEncoding(UTF_8);
        return messageResource;
    }

    @Bean
    public LocaleResolver localeResolver() {
        SessionLocaleResolver slr = new SessionLocaleResolver();
        slr.setDefaultLocale(new Locale(FA));
        return slr;
    }
}
