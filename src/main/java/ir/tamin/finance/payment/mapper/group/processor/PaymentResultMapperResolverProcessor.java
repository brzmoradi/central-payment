package ir.tamin.finance.payment.mapper.group.processor;

import ir.tamin.finance.payment.dto.payment.PaymentResult;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.mapper.group.abstraction.PaymentResultMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class PaymentResultMapperResolverProcessor <E extends PaymentEntity, R extends PaymentResult>{

    private final Map<SystemTypeEnum, PaymentResultMapper<?, ?>> mapperResolvers;

    public PaymentResultMapperResolverProcessor(List<PaymentResultMapper<?, ?>> mappers) {
        this.mapperResolvers = mappers.stream()
                .collect(Collectors.toMap(
                        PaymentResultMapper::getSystemType,
                        Function.identity(),
                        (a, b) -> {
                            throw new IllegalStateException(
                                    "Duplicate mapper for systemType: " + a.getSystemType()
                            );
                        }
                ));
    }


    @SuppressWarnings("unchecked")
    public
    PaymentResultMapper<E, R> getMapper(SystemTypeEnum systemType) {

        PaymentResultMapper<?, ?> mapper = mapperResolvers.get(systemType);

        if (mapper == null) {
            throw new IllegalStateException("No mapper for systemType: " + systemType);
        }

        return (PaymentResultMapper<E, R>) mapper;
    }
}


