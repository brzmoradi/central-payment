package ir.tamin.finance.payment.mapper;

import ir.tamin.finance.payment.dto.audit.AuditResult;
import ir.tamin.finance.payment.dto.bank.BankResult;
import ir.tamin.finance.payment.dto.payment.AggregateTypeResult;
import ir.tamin.finance.payment.dto.payment.PaymentSourceResult;
import ir.tamin.finance.payment.dto.payment.setting.AggregateAccountSettingAuditResult;
import ir.tamin.finance.payment.dto.payment.setting.AggregateAccountSettingResult;
import ir.tamin.finance.payment.dto.payment.setting.CreateAggregateAccountSettingCommand;
import ir.tamin.finance.payment.dto.systemtype.SystemTypeResult;
import ir.tamin.finance.payment.entity.AggregateAccountSettingEntity;
import ir.tamin.finance.payment.entity.BankEntity;
import ir.tamin.finance.payment.enums.AggregateType;
import ir.tamin.finance.payment.enums.PaymentSourceEnum;
import ir.tamin.finance.payment.service.AggregationTypeWrapperService;
import ir.tamin.finance.payment.service.BankService;
import ir.tamin.finance.payment.service.PaymentSourceService;
import ir.tamin.finance.payment.service.SystemTypeService;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring")
public abstract class AggregateAccountSettingMapper {

    @Autowired
    private PaymentSourceService paymentSourceService;

    @Autowired
    private BankService bankService;

    @Autowired
    private SystemTypeService systemTypeService;

    @Autowired
    private AggregationTypeWrapperService aggregationTypeWrapperService;

    @Mapping(source = "bankId", target = "bank.id")
    @Mapping(source = "systemTypeId", target = "systemType.id")
    public abstract AggregateAccountSettingEntity toEntity(CreateAggregateAccountSettingCommand createSettingPaymentGroupCommand);

    @Mapping(source = "systemType.id", target = "systemType", qualifiedByName = "toSystemType")
    @Mapping(source = "aggregateType", target = "aggregateTypeEnum")
    @Mapping(
            target = "aggregateTitle",
            expression = "java(buildAggregateTitle(settingPaymentGroupEntity))"
    )
    public abstract AggregateAccountSettingResult toResult(AggregateAccountSettingEntity settingPaymentGroupEntity);

    public abstract AggregateAccountSettingAuditResult toAuditResult(AggregateAccountSettingEntity settingPaymentGroupEntity);

    @Mapping(source = "changeType", target = "changeType", qualifiedByName = "toChangeType")
    public abstract AuditResult<AggregateAccountSettingAuditResult> toAuditResults(AuditResult<AggregateAccountSettingEntity> input);

    PaymentSourceResult toPaymentSource(PaymentSourceEnum paymentSource) {
        if (paymentSource == null)
            return null;
        return paymentSourceService.get(paymentSource);
    }

    @Named("toChangeType")
    public String toChangeType(String changeType) {
        switch (changeType) {
            case "ADD":
                return "ایجاد شده";
            case "MOD":
                return "تغییر کرده";

            default:
                return changeType;
        }
    }


    BankResult toBankResult(BankEntity bank) {
        return bankService.getBankById(bank.getId());
    }

    AggregateTypeResult toPaymentAggregationType(AggregateType paymentAggregationType) {
        if (paymentAggregationType == null)
            return null;
        return aggregationTypeWrapperService.get(paymentAggregationType);
    }

    @Named("toSystemType")
    public SystemTypeResult toSystemTypeResult(Integer systemTypeId) {
        return systemTypeService.getSystemTypeById(systemTypeId);
    }

    protected String buildAggregateTitle(AggregateAccountSettingEntity entity) {
        if (entity == null) {
            return null;
        }

        return String.format("%s (%s) - %s",
                entity.getTitle(),
                entity.getAccountNumber(),
                entity.getBank().getTitle());
    }
}
