package ir.tamin.finance.payment.service.group;

import ir.tamin.finance.payment.dto.createlist.PensionPaymentGroupCreateCommand;
import ir.tamin.finance.payment.dto.payment.PensionPaymentResult;
import ir.tamin.finance.payment.entity.PensionPaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.mapper.group.processor.PaymentResultMapperResolverProcessor;
import ir.tamin.finance.payment.repository.payment.group.ListCalculatePaymentGroupRepository;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.TemporaryBranchService;
import ir.tamin.finance.payment.service.group.abstraction.ListCalculatePaymentGroupServiceImpl;
import ir.tamin.finance.payment.service.predicate.PaymentGroupCreatePredicateProcessor;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;

@Service
public class ListCalculatePensionPaymentGroupService extends ListCalculatePaymentGroupServiceImpl<PensionPaymentEntity, PensionPaymentResult, PensionPaymentGroupCreateCommand> {


    public ListCalculatePensionPaymentGroupService(PaymentResultMapperResolverProcessor<PensionPaymentEntity, PensionPaymentResult> mapperResolverProcessor,
                                                   ListCalculatePaymentGroupRepository<PensionPaymentEntity> repository,
                                                   PaymentGroupCreatePredicateProcessor<PensionPaymentGroupCreateCommand> predicateProcessor,
                                                   SystemTypeService systemTypeService, TemporaryBranchService temporaryBranchService) {

        super(mapperResolverProcessor, repository, predicateProcessor, systemTypeService, temporaryBranchService);
    }

    @Override
    protected Class<PensionPaymentGroupCreateCommand> getCommandClass() {
        return PensionPaymentGroupCreateCommand.class;
    }


    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }

    @Override
    protected void validate(PensionPaymentGroupCreateCommand command) {
        super.validate(command);
        if (CollectionUtils.isEmpty(command.getBranchIds())) {
            throw new BadRequestException("branch.ids.must.not.be.empty");
        }
    }
}
