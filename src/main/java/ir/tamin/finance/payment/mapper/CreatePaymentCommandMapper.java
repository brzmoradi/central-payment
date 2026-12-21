package ir.tamin.finance.payment.mapper;

import ir.tamin.finance.payment.dto.payment.PaymentCommand;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.entity.ReferencedPaymentEntity;
import ir.tamin.finance.payment.entity.ReturnPaymentDetailEntity;
import ir.tamin.finance.payment.enums.PaymentSourceEnum;
import ir.tamin.finance.payment.util.PersianDateConverter;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapping;

import java.util.Optional;

public interface CreatePaymentCommandMapper<C extends PaymentCommand, E extends PaymentEntity> {
    @Mapping(target = "periodPersianMonthDate", expression = "java(resolvePeriodPersianMonthDate(command))")
    E toEntity(C command , ReferencedPaymentEntity referencedPaymentEntity);

    default PaymentSourceEnum paymentSource(Integer paymentSource) {
        return PaymentSourceEnum.find(paymentSource);
    }

}
