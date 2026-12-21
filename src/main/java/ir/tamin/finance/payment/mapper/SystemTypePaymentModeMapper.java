package ir.tamin.finance.payment.mapper;

import ir.tamin.finance.payment.dto.payment.PaymentModeResult;
import ir.tamin.finance.payment.dto.systemtype.paymentmode.SystemTypePaymentModeCreationCommand;
import ir.tamin.finance.payment.dto.systemtype.paymentmode.SystemTypePaymentModeResult;
import ir.tamin.finance.payment.entity.SystemTypePaymentModeEntity;
import ir.tamin.finance.payment.enums.PaymentMode;
import ir.tamin.finance.payment.service.PaymentModeWrapperService;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring")
public abstract class SystemTypePaymentModeMapper {
    @Autowired
    private PaymentModeWrapperService paymentModeWrapperService;

    @Mapping(source = "paymentMode", target = "paymentModeEnum")
    public abstract SystemTypePaymentModeResult toResult(SystemTypePaymentModeEntity systemTypePaymentModeEntity);

    @Mapping(source = "systemTypeId", target = "systemType.id")

    public abstract SystemTypePaymentModeEntity toEntity(SystemTypePaymentModeCreationCommand systemTypePaymentModeCreationCommand);


    protected PaymentModeResult toPaymentModeResult(PaymentMode paymentMode) {
        return paymentModeWrapperService.get(paymentMode);
    }

}
