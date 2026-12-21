package ir.tamin.finance.payment.service.customerclub;

import ir.tamin.finance.payment.dto.customerclub.CustomerClubPaymentGroupCreateCommand;
import ir.tamin.finance.payment.dto.payment.customerclub.CustomerClubPaymentResult;
import ir.tamin.finance.payment.entity.CustomerClubPaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.mapper.group.processor.PaymentResultMapperResolverProcessor;
import ir.tamin.finance.payment.repository.payment.group.ListCalculatePaymentGroupRepository;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.TemporaryBranchService;
import ir.tamin.finance.payment.service.group.abstraction.ListCalculatePaymentGroupServiceImpl;
import ir.tamin.finance.payment.service.predicate.PaymentGroupCreatePredicateProcessor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.Objects;

@Service
public class CustomerClubPaymentGroupCalculateDetailService extends
        ListCalculatePaymentGroupServiceImpl<CustomerClubPaymentEntity, CustomerClubPaymentResult, CustomerClubPaymentGroupCreateCommand> {


    public CustomerClubPaymentGroupCalculateDetailService(PaymentResultMapperResolverProcessor<CustomerClubPaymentEntity, CustomerClubPaymentResult> mapperResolverProcessor, ListCalculatePaymentGroupRepository<CustomerClubPaymentEntity> repository, PaymentGroupCreatePredicateProcessor<CustomerClubPaymentGroupCreateCommand> predicateProcessor, SystemTypeService systemTypeService, TemporaryBranchService temporaryBranchService) {
        super(mapperResolverProcessor, repository, predicateProcessor, systemTypeService, temporaryBranchService);
    }

    @Override
    protected Class<CustomerClubPaymentGroupCreateCommand> getCommandClass() {
        return CustomerClubPaymentGroupCreateCommand.class;
    }


    @Override
    protected void validate(CustomerClubPaymentGroupCreateCommand command) {
        super.validate(command);
        if (!CollectionUtils.isEmpty(command.getBranchIds())){
            throw new BadRequestException("branch.ids.are.not.allowed.to.be.set");
        }

    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }

}
