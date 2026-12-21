package ir.tamin.finance.payment.service.group;

import ir.tamin.finance.payment.dto.createlist.PensionPaymentGroupCreateCommand;
import ir.tamin.finance.payment.entity.PensionPaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.repository.payment.group.CreatePaymentGroupDetailRepository;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.PaymentService;
import ir.tamin.finance.payment.service.PaymentStatusService;
import ir.tamin.finance.payment.service.AggregateAccountSettingService;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.group.abstraction.CreatePaymentGroupDetailServiceImpl;
import ir.tamin.finance.payment.service.predicate.PaymentGroupCreatePredicateProcessor;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;

@Service
public class CreatePensionPaymentDetailService extends CreatePaymentGroupDetailServiceImpl<PensionPaymentEntity, PensionPaymentGroupCreateCommand> {
    public CreatePensionPaymentDetailService(SystemTypeService systemTypeService, CreatePaymentGroupDetailRepository<PensionPaymentEntity> repository, PaymentGroupCreatePredicateProcessor<PensionPaymentGroupCreateCommand> predicateProcessor, CalculatePaymentGroupServiceProcessor<PensionPaymentGroupCreateCommand> calculatePaymentProcessor, PaymentGroupService paymentGroupService, AggregateAccountSettingService aggregateAccountSettingService, PaymentStatusService paymentStatusService, PaymentService paymentService, MessageResourceHelper messageResourceHelper) {
        super(systemTypeService, repository, predicateProcessor, calculatePaymentProcessor, paymentGroupService, aggregateAccountSettingService, paymentStatusService, paymentService, messageResourceHelper);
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
        if (command.getPaymentMode() == null) {
            throw new BadRequestException("payment.mode.must.not.be.empty");
        }

        if (command.getPaymentSource() == null) {
            throw new BadRequestException("payment.source.must.not.be.empty");
        }

        if (CollectionUtils.isEmpty(command.getBranchIds())) {
            throw new BadRequestException("branch.ids.must.not.be.empty");
        }

    }
}
