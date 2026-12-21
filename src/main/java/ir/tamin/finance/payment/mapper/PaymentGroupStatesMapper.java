package ir.tamin.finance.payment.mapper;

import ir.tamin.finance.payment.dto.payment.group.CreatePaymentGroupStatusCommand;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupStatesResult;
import ir.tamin.finance.payment.entity.PaymentGroupStatesEntity;
import ir.tamin.finance.payment.enums.PaymentGroupStatus;
import ir.tamin.finance.payment.service.PaymentGroupStatusWrapperService;
import org.mapstruct.Mapper;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring")
public abstract class PaymentGroupStatesMapper {
    @Autowired
    private PaymentGroupStatusWrapperService paymentGroupStatusWrapperService;

    public abstract PaymentGroupStatesEntity toEntity(CreatePaymentGroupStatusCommand createPaymentGroupStatusCommand);

    public abstract PaymentGroupStatesResult toResult(PaymentGroupStatesEntity paymentGroupStatesEntity);


    public String toPaymentGroupStatus(PaymentGroupStatus paymentGroupStatus) {
        return paymentGroupStatusWrapperService.get(paymentGroupStatus).title();
    }


}
