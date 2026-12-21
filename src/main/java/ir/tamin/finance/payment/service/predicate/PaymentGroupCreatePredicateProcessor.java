package ir.tamin.finance.payment.service.predicate;

import ir.tamin.finance.payment.dto.createlist.PaymentGroupCreateCommand;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.service.predicate.resolver.PaymentGroupCreatePredicateResolver;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component

public class PaymentGroupCreatePredicateProcessor<C extends PaymentGroupCreateCommand> {

    private final Map<SystemTypeEnum, PaymentGroupCreatePredicateResolver<C>> resolverMap;


    public PaymentGroupCreatePredicateProcessor(List<PaymentGroupCreatePredicateResolver<C>> resolvers) {

        if (CollectionUtils.isEmpty(resolvers)) {
            throw new IllegalStateException("payment group create predicate resolversImpls cannot be null");
        }
        this.resolverMap = resolvers.stream()
                .collect(Collectors.toMap(
                        PaymentGroupCreatePredicateResolver::getSystemType,
                        Function.identity()
                ));
    }

    public PaymentGroupCreatePredicateResolver<C>
    getResolver(SystemTypeEnum type, Class<C> commandType) {
        PaymentGroupCreatePredicateResolver<C> resolver = resolverMap.get(type);
        if (resolver == null) {
            throw new IllegalArgumentException("No payment group create predicate resolver for type: " + type);
        }

        if (!resolver.getCommandType().equals(commandType)) {
            throw new IllegalStateException(
                    "Resolver type mismatch. Expected: " + commandType +
                            " but got: " + resolver.getCommandType()
            );
        }

        return resolver;
    }

}
