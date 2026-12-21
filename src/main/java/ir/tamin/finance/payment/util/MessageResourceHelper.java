package ir.tamin.finance.payment.util;

import ir.tamin.finance.payment.configuration.MessageResource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.logging.log4j.util.Strings;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Locale;

@Component
@RequiredArgsConstructor
@Slf4j
public class MessageResourceHelper {

    private final MessageResource messageResource;

    private final Locale LOCALE_FA = Locale.of("FA", "IR");

    public String getMessage(String messageKey, Object... args) {
        Object[] safeArgs = Arrays.stream(args)
                .map(arg -> arg instanceof Number ? String.valueOf(arg) : arg)
                .toArray();
        return messageResource.messageSource().getMessage(messageKey, safeArgs, messageKey, LOCALE_FA);
    }

    public String getMessage(String messageKey, Locale locale, Object... args) {
        Object[] safeArgs = Arrays.stream(args)
                .map(arg -> arg instanceof Number ? String.valueOf(arg) : arg)
                .toArray();
        return messageResource.messageSource().getMessage(messageKey, safeArgs, messageKey, locale);
    }

    public String getMessage(String messageKey, Locale locale) {
        return messageResource.messageSource().getMessage(messageKey, Strings.EMPTY_ARRAY, messageKey, locale);
    }


}
