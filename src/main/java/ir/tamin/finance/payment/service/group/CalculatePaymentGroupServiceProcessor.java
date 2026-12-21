package ir.tamin.finance.payment.service.group;

import ir.tamin.finance.payment.dto.createlist.PaymentGroupCreateCommand;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.service.group.abstraction.CalculatePaymentGroupService;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class CalculatePaymentGroupServiceProcessor<C extends PaymentGroupCreateCommand> {

    private final Map<SystemTypeEnum, CalculatePaymentGroupService<C>> resolvers;

    public CalculatePaymentGroupServiceProcessor(List<CalculatePaymentGroupService<C>> implementations) {
        resolvers = implementations.stream().collect(Collectors.toMap(CalculatePaymentGroupService::getSystemType, Function.identity()));
    }

    public CalculatePaymentGroupService<C> getResolver(SystemTypeEnum systemType) {
        CalculatePaymentGroupService<C> resolver = resolvers.get(systemType);
        if (resolver == null) {
            throw new IllegalStateException("No such resolver for system type: " + systemType);
        }
        return resolver;
    }
}
