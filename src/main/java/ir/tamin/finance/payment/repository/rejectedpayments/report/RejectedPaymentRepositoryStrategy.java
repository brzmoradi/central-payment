package ir.tamin.finance.payment.repository.rejectedpayments.report;

import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.repository.RejectedPaymentNativeRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class RejectedPaymentRepositoryStrategy {

    private final RejectedPaymentNativeRepository<?, ?> defaultRepository;
    private final Map<SystemTypeEnum, RejectedPaymentNativeRepository<?, ?>> repositoryMap;

    public RejectedPaymentRepositoryStrategy(RejectedPaymentNativeRepository<?, ?> rejectedPaymentNativeRepository,
                                             List<RejectedPaymentNativeRepository<?, ?>> rejectedPaymentNativeRepositories) {

        this.defaultRepository = rejectedPaymentNativeRepository;
        this.repositoryMap = rejectedPaymentNativeRepositories.stream()
                .collect(Collectors.toMap(RejectedPaymentNativeRepository::getSystemType, Function.identity()));
    }

    public RejectedPaymentNativeRepository<?, ?> getRejectedPaymentRepositoryStrategy(SystemTypeEnum systemType) {
        if (systemType == null) {
            return defaultRepository;
        }

        var repo = repositoryMap.get(systemType);
        return repo != null ? repo : defaultRepository;
    }

}
