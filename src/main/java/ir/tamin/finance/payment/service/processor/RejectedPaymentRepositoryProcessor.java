package ir.tamin.finance.payment.service.processor;

import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentDTO;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.repository.RejectedPaymentNativeQueryRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Repository
public class RejectedPaymentRepositoryProcessor<R extends RejectedPaymentDTO> {


    private final Map<SystemTypeEnum, RejectedPaymentNativeQueryRepository<R>> repositoryMap;


    public RejectedPaymentRepositoryProcessor(List<RejectedPaymentNativeQueryRepository<R>> repositoryMap) {
        this.repositoryMap = repositoryMap
                .stream()
                .collect(Collectors.toMap(RejectedPaymentNativeQueryRepository::getSystemType, Function.identity()));
    }

    public RejectedPaymentNativeQueryRepository<R> getRepository(SystemTypeEnum systemType) {
        return repositoryMap.get(systemType);
    }
}
