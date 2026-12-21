package ir.tamin.finance.payment.repository.payment;

import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.PaymentTypeNotSupportedException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
@Slf4j
public class PaymentTableResolverProcessor<E extends PaymentEntity> {
    private final Map<SystemTypeEnum, PaymentTableResolver<E>> paymentTableResolvers;
    private final PaymentTableResolver<E> commonResolver;
    @Autowired
    @SuppressWarnings("unchecked")
    public PaymentTableResolverProcessor(List<PaymentTableResolver<E>> paymentTableResolvers, CommonPaymentTableResolver commonResolver) {
        this.commonResolver = (PaymentTableResolver<E>) commonResolver;
        this.paymentTableResolvers = paymentTableResolvers.stream()
                .filter(r -> r.getSystemType() != null)
                .collect(Collectors.toMap(PaymentTableResolver::getSystemType, Function.identity()));
    }

    public PaymentTableResolver<E> getPaymentTableResolver(SystemTypeEnum systemType) {
        PaymentTableResolver<E> paymentTableResolver = paymentTableResolvers.get(systemType);
        if (paymentTableResolver == null) {
            throw new PaymentTypeNotSupportedException();
        }
        return paymentTableResolver;
    }
    public PaymentTableResolver<E> getPaymentTableResolver(Optional<SystemTypeEnum> systemTypeOpt) {
        return systemTypeOpt.map(this::getPaymentTableResolver).orElse(commonResolver);
    }
}
