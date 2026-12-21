package ir.tamin.finance.payment.mapper.processor;

import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentDTO;
import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentResult;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.mapper.abstraction.RejectedPaymentMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class RejectedPaymentProcessorMapper<D extends RejectedPaymentDTO, R extends RejectedPaymentResult> {


    private final Map<SystemTypeEnum, RejectedPaymentMapper<D, R>> cacheMap;


    public RejectedPaymentProcessorMapper(List<RejectedPaymentMapper<D, R>> rejectedPaymentMapperImplementations) {


        this.cacheMap = rejectedPaymentMapperImplementations.stream().collect(Collectors.toMap(RejectedPaymentMapper::getSystemType, Function.identity()));
    }

    public RejectedPaymentMapper<D, R> getMapper(SystemTypeEnum systemType) {
        return cacheMap.get(systemType);
    }

}
