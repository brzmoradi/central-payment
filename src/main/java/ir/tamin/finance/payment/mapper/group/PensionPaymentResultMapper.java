package ir.tamin.finance.payment.mapper.group;

import ir.tamin.finance.payment.dto.branch.BranchGetAllResult;
import ir.tamin.finance.payment.dto.payment.PensionPaymentResult;
import ir.tamin.finance.payment.entity.PensionPaymentEntity;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.mapper.group.abstraction.AbstractPaymentResultMapper;
import ir.tamin.finance.payment.mapper.group.abstraction.PaymentResultMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public abstract class PensionPaymentResultMapper
        extends AbstractPaymentResultMapper
        implements PaymentResultMapper<PensionPaymentEntity, PensionPaymentResult> {

    @Override
    @Mapping(target = "bank", source = "referencedPayment.bank")
    @Mapping(target = "system", source = "referencedPayment.system")
    @Mapping(target = "subSystem", source = "referencedPayment.subSystem")
    @Mapping(target = "branch", source = "referencedPayment.branch.code", qualifiedByName = "mapBranch")
    @Mapping(target = "alphabet", source = "alphabetCode")
    @Mapping(target = "lastStatusEnum", source = "lastStatus")
    public abstract PensionPaymentResult toResult(PensionPaymentEntity paymentEntity);

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }

    @Named("mapBranch")
    protected BranchGetAllResult mapBranchWrapper(String code) {
        return super.mapBranch(code);
    }

    @Override
    public Class<PensionPaymentEntity> getEntityType() {
        return PensionPaymentEntity.class;
    }

    @Override
    public Class<PensionPaymentResult> getResultType() {
        return PensionPaymentResult.class;
    }
}
