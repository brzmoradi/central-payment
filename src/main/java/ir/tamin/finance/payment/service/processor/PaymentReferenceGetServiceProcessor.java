package ir.tamin.finance.payment.service.processor;

import ir.tamin.finance.payment.dto.payment.PaymentResult;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.service.abstraction.PaymentReferenceGetService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class PaymentReferenceGetServiceProcessor<R extends PaymentResult> {

    private final Map<SystemTypeEnum, PaymentReferenceGetService<R>> serviceMap;


    public PaymentReferenceGetServiceProcessor(List<PaymentReferenceGetService<R>> services) {
        this.serviceMap = services.stream()
                .collect(Collectors.toMap(PaymentReferenceGetService::getSystemType, Function.identity()));
    }


    public PaymentReferenceGetService<R> getService(SystemTypeEnum systemType) {
        var service = serviceMap.get(systemType);
        if (service == null) {
            throw new IllegalStateException("No such PaymentReferenceGetService for system type: " + systemType);
        }
        return service;
    }

}
