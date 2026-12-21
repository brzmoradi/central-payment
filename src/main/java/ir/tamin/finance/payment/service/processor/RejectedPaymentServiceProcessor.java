package ir.tamin.finance.payment.service.processor;

import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.service.RejectedPaymentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class RejectedPaymentServiceProcessor {

    private final Map<SystemTypeEnum, RejectedPaymentService> rejectedPaymentServices;

    public RejectedPaymentServiceProcessor(List<RejectedPaymentService> rejectedPaymentServices) {
        this.rejectedPaymentServices = rejectedPaymentServices
                .stream()
                .collect(Collectors.toMap(RejectedPaymentService::getSystemType, Function.identity()));
    }


    public RejectedPaymentService getService(SystemTypeEnum systemType) {
        RejectedPaymentService service = rejectedPaymentServices.get(systemType);
        if (service == null) {
            throw new BadRequestException("No such service for system type: " + systemType);
        }
        return service;
    }

}
