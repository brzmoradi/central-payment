package ir.tamin.finance.payment.service.processor;

import ir.tamin.finance.payment.dto.payment.PaymentResult;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.mapper.file.BankRejectedPaymentInitState.BankRejectedPaymentInitStateMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class BankRejectedPensionPaymentInitStateMapperProcessor<R extends PaymentResult, T> {


    private final Map<SystemTypeEnum, BankRejectedPaymentInitStateMapper<R, T>> mapperResolvers;

    public BankRejectedPensionPaymentInitStateMapperProcessor(List<BankRejectedPaymentInitStateMapper<R, T>> mappers) {
        this.mapperResolvers = mappers.stream()
                .collect(Collectors.toMap(BankRejectedPaymentInitStateMapper::getSystemType, Function.identity()));
    }

    public BankRejectedPaymentInitStateMapper<R, T> getMapper(SystemTypeEnum systemType) {
        BankRejectedPaymentInitStateMapper<R, T> mapper = mapperResolvers.get(systemType);
        if (mapper == null) {
            throw new IllegalStateException("No such mapper for system type: " + systemType);
        }
        return mapper;
    }
}
