package ir.tamin.finance.payment.configuration.jpa;

import ir.tamin.springframework.security.tokencontext.TokenContext;
import ir.tamin.springframework.security.tokencontext.User;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.support.ScopeNotActiveException;
import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Objects;
import java.util.Optional;


@RequiredArgsConstructor
@Component("auditorAware")
public class AuditorProvider implements AuditorAware<String> {


    private static final String SYSTEM_USER = "SYSTEM";

    private final ObjectProvider<TokenContext> tokenContextProvider;

    @Override
    public Optional<String> getCurrentAuditor() {

        // 1. HTTP/Security context
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        if (authentication != null
                && authentication.getPrincipal() instanceof User user) {

            return Optional.of(user.getUsername());
        }

        // 2. Request scoped TokenContext
        try {
            TokenContext tokenContext = tokenContextProvider.getObject();

            User currentUser = tokenContext.getCurrentUser();

            if (currentUser != null
                    && currentUser != User.ANONYMOUS) {

                return Optional.ofNullable(currentUser.getName());
            }

        } catch (ScopeNotActiveException ignored) {
            // Scheduler / Kafka Consumer / Batch
        }

        // 3. System initiated operation
        return Optional.of(SYSTEM_USER);
    }
}