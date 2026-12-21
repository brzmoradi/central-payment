package ir.tamin.finance.payment.service.group;

import ir.tamin.finance.payment.dto.createlist.PensionPaymentGroupCreateCommand;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.mapper.PaymentGroupCreateResultMapper;
import ir.tamin.finance.payment.repository.payment.group.CalculatePaymentGroupRepository;
import ir.tamin.finance.payment.service.AlphabetService;
import ir.tamin.finance.payment.service.BankService;
import ir.tamin.finance.payment.service.AggregateAccountSettingService;
import ir.tamin.finance.payment.service.SubSystemTypeService;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.TemporaryBranchService;
import ir.tamin.finance.payment.service.group.abstraction.CalculatePaymentGroupServiceImpl;
import ir.tamin.finance.payment.service.pension.PensionAggregateAccountSettingGetService;
import ir.tamin.finance.payment.service.predicate.PaymentGroupCreatePredicateProcessor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

@Service
public class CalculatePensionPaymentGroupService extends CalculatePaymentGroupServiceImpl<PensionPaymentGroupCreateCommand> {

    public CalculatePensionPaymentGroupService(CalculatePaymentGroupRepository calculatePaymentGroupRepository,
                                               BankService bankService,
                                               SubSystemTypeService subSystemTypeService,
                                               AlphabetService alphabetService,
                                               PaymentGroupCreatePredicateProcessor<PensionPaymentGroupCreateCommand> predicateProcessor,
                                               TemporaryBranchService temporaryBranchService,
                                               PaymentGroupCreateResultMapper paymentGroupCreateResultMapper,
                                               SystemTypeService systemTypeService,
                                               PensionAggregateAccountSettingGetService aggregateAccountSettingService) {

        super(calculatePaymentGroupRepository, bankService, subSystemTypeService, alphabetService, predicateProcessor, temporaryBranchService, paymentGroupCreateResultMapper, systemTypeService, aggregateAccountSettingService);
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
