package ir.tamin.finance.payment.mapper.group;

import ir.tamin.finance.payment.dto.branch.BranchGetAllResult;
import ir.tamin.finance.payment.dto.customerclub.applicationtype.CustomerClubApplicationTypeResult;
import ir.tamin.finance.payment.dto.payment.customerclub.CustomerClubPaymentResult;
import ir.tamin.finance.payment.entity.CustomerClubPaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.mapper.group.abstraction.AbstractPaymentResultMapper;
import ir.tamin.finance.payment.mapper.group.abstraction.PaymentResultMapper;
import ir.tamin.finance.payment.service.customerclub.CustomerClubApplicationTypeService;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring")
public abstract class CustomerClubPaymentResultMapper
        extends AbstractPaymentResultMapper
        implements PaymentResultMapper<CustomerClubPaymentEntity, CustomerClubPaymentResult> {

    @Autowired
    private CustomerClubApplicationTypeService customerClubApplicationTypeService;

    @Override
    @Mapping(target = "bank", source = "referencedPayment.bank")
    @Mapping(target = "system", source = "referencedPayment.system")
    @Mapping(target = "subSystem", source = "referencedPayment.subSystem")
    @Mapping(target = "branch", source = "referencedPayment.branch.code", qualifiedByName = "mapBranch")
    @Mapping(target = "lastStatusEnum", source = "lastStatus")
    public abstract CustomerClubPaymentResult toResult(CustomerClubPaymentEntity paymentEntity);

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }

    @Named("mapBranch")
    protected BranchGetAllResult mapBranchWrapper(String code) {
        return super.mapBranch(code);
    }

    @Override
    public Class<CustomerClubPaymentEntity> getEntityType() {
        return CustomerClubPaymentEntity.class;
    }

    @Override
    public Class<CustomerClubPaymentResult> getResultType() {
        return CustomerClubPaymentResult.class;
    }

    protected CustomerClubApplicationTypeResult toApplicationType(Integer applicationType) {
        return customerClubApplicationTypeService.getCustomerClubApplicationType(applicationType);
    }
}
