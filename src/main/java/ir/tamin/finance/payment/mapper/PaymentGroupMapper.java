package ir.tamin.finance.payment.mapper;

import ir.tamin.finance.payment.dto.payment.PaymentSourceResult;
import ir.tamin.finance.payment.dto.payment.group.CreatePaymentGroupQueryCommand;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupResult;
import ir.tamin.finance.payment.entity.AggregateAccountSettingEntity;
import ir.tamin.finance.payment.entity.PaymentGroupEntity;
import ir.tamin.finance.payment.enums.PaymentGroupStatus;
import ir.tamin.finance.payment.enums.PaymentMode;
import ir.tamin.finance.payment.enums.PaymentSourceEnum;
import ir.tamin.finance.payment.service.PaymentGroupStatusWrapperService;
import ir.tamin.finance.payment.service.PaymentModeWrapperService;
import ir.tamin.finance.payment.service.PaymentSourceService;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring")
public abstract class PaymentGroupMapper {
    @Autowired
    private PaymentGroupStatusWrapperService paymentGroupStatusWrapperService;
    @Autowired
    private PaymentModeWrapperService paymentModeService;

    @Autowired
    private PaymentSourceService paymentSourceService;

    @Autowired
    private AggregateAccountSettingMapper aggregateAccountSettingMapper;

    @Mapping(target = "bank.id", source = "bankId")
    @Mapping(target = "system.id", source = "systemId")
    @Mapping(target = "aggregateAccountSetting", source = "aggregateAccountSettingId")
    public abstract PaymentGroupEntity toEntity(CreatePaymentGroupQueryCommand createPaymentGroupQueryCommand);

    @Mapping(target = "lastStatusEnum", source = "lastStatus")
    @Mapping(target = "paymentModeEnum", source = "paymentMode")
    @Mapping(target = "paymentSourceEnum", source = "paymentSource")
    @Mapping(target =  "aggregateAccountSetting.aggregateTypeEnum",source = "aggregateAccountSetting.aggregateType")
    public abstract PaymentGroupResult toResult(PaymentGroupEntity paymentGroup);

    public String toPaymentGroupStatus(PaymentGroupStatus paymentGroupStatus) {
        return paymentGroupStatusWrapperService.get(paymentGroupStatus).title();
    }

    public String toPaymentMode(PaymentMode paymentMode) {
        return paymentModeService.get(paymentMode).title();
    }

    protected AggregateAccountSettingEntity mapSettingPaymentGroup(Long id) {
        if (id == null) return null;
        AggregateAccountSettingEntity entity = new AggregateAccountSettingEntity();
        entity.setId(id);
        return entity;
    }

    protected PaymentSourceResult mapPaymentSource(PaymentSourceEnum paymentSource) {
        if (paymentSource == null) return null;
        PaymentSourceResult paymentSourceResult = paymentSourceService.get(paymentSource);
        if (paymentSourceResult == null)
            return null;
        return paymentSourceResult;
    }
}
