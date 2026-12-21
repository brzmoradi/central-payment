package ir.tamin.finance.payment.mapper;

import ir.tamin.finance.payment.dto.payment.PaymentStatusWrapperResult;
import ir.tamin.finance.payment.dto.payment.state.CreatePaymentStatesCmd;
import ir.tamin.finance.payment.dto.payment.state.PaymentStatesResult;
import ir.tamin.finance.payment.entity.PaymentStatesEntity;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.service.PaymentStatusWrapperService;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring")
public abstract class PaymentStatesMapper {
    @Autowired
    private PaymentStatusWrapperService paymentStatusWrapperService;

    @Mapping(target = "payment.id", source = "paymentId")
    public abstract PaymentStatesEntity toEntity(CreatePaymentStatesCmd createPaymentStatesCmd);

    @Mapping(target = "paymentId", source = "payment.id")
    @Mapping(target = "statusResult", source = "status")
    public abstract PaymentStatesResult toResult(PaymentStatesEntity paymentStatesEntity);

    protected PaymentStatusWrapperResult toPaymentStatus(PaymentStatus paymentStatus) {
        return paymentStatusWrapperService.get(paymentStatus);
    }
}
