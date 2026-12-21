package ir.tamin.finance.payment.mapper.customerclub;

import ir.tamin.finance.payment.dto.payment.PaymentCommand;
import ir.tamin.finance.payment.dto.payment.PaymentSourceResult;
import ir.tamin.finance.payment.dto.payment.customerclub.CustomerClubPaymentCommand;
import ir.tamin.finance.payment.entity.CustomerClubPaymentEntity;
import ir.tamin.finance.payment.entity.ReferencedPaymentEntity;
import ir.tamin.finance.payment.entity.ReturnPaymentDetailEntity;
import ir.tamin.finance.payment.enums.PaymentSourceEnum;
import ir.tamin.finance.payment.enums.PublishStatus;
import ir.tamin.finance.payment.mapper.CreatePaymentCommandMapper;
import ir.tamin.finance.payment.service.PaymentSourceService;
import ir.tamin.finance.payment.util.PersianDateConverter;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;
import java.util.Optional;

@Mapper(componentModel = "spring")
public abstract class CustomerClubPaymentCreateCommandMapper implements CreatePaymentCommandMapper<CustomerClubPaymentCommand, CustomerClubPaymentEntity> {

    @Autowired
    private PaymentSourceService paymentSourceService;

    @Mapping(target = "periodPersianMonthDate", expression = "java(resolvePeriodPersianMonthDate(command))")
    @Mapping(
            target = "referencedPayment",
            source = "referencedPaymentEntity"
    )
    public abstract CustomerClubPaymentEntity toEntity(CustomerClubPaymentCommand command, ReferencedPaymentEntity referencedPaymentEntity);

    public PaymentSourceResult paymentSource(PaymentSourceEnum paymentSource) {
        return paymentSourceService.get(paymentSource);
    }


    public Integer resolvePeriodPersianMonthDate(PaymentCommand paymentCommand) {
        return Optional
                .ofNullable(paymentCommand.getPeriodPersianMonthDate())
                .orElse(PersianDateConverter.toMonthDate(paymentCommand.getEffectivePersianDate()));
    }

    @AfterMapping
    protected void addReturnPaymentDetail(
            CustomerClubPaymentCommand command,
            @MappingTarget CustomerClubPaymentEntity payment
    ) {
        ReturnPaymentDetailEntity detail = new ReturnPaymentDetailEntity();

        detail.setPayment(payment);

        if (payment.getReferencedPayment() != null) {
            detail.setSystemType(
                    payment.getReferencedPayment().getSystem()
            );
        }
        detail.setPublishStatus(PublishStatus.INIT);
        detail.setCreatedDate(LocalDateTime.now());
        payment.getReturnPaymentDetails().add(detail);
    }
}
