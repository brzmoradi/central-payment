package ir.tamin.finance.payment.service.customerclub;

import ir.tamin.finance.payment.dto.customerclub.CustomerClubPaymentGroupCreateCommand;
import ir.tamin.finance.payment.entity.CustomerClubPaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.repository.payment.group.CreatePaymentGroupDetailRepository;
import ir.tamin.finance.payment.service.AggregateAccountSettingService;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.PaymentService;
import ir.tamin.finance.payment.service.PaymentStatusService;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.group.CalculatePaymentGroupServiceProcessor;
import ir.tamin.finance.payment.service.group.abstraction.CreatePaymentGroupDetailServiceImpl;
import ir.tamin.finance.payment.service.predicate.PaymentGroupCreatePredicateProcessor;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import org.springframework.stereotype.Service;

@Service
public class CustomerClubPaymentGroupCreateService extends CreatePaymentGroupDetailServiceImpl<CustomerClubPaymentEntity, CustomerClubPaymentGroupCreateCommand> {

    public CustomerClubPaymentGroupCreateService(SystemTypeService systemTypeService, CreatePaymentGroupDetailRepository<CustomerClubPaymentEntity> repository, PaymentGroupCreatePredicateProcessor<CustomerClubPaymentGroupCreateCommand> predicateProcessor, CalculatePaymentGroupServiceProcessor<CustomerClubPaymentGroupCreateCommand> calculatePaymentProcessor, PaymentGroupService paymentGroupService, AggregateAccountSettingService aggregateAccountSettingService, PaymentStatusService paymentStatusService, PaymentService paymentService, MessageResourceHelper messageResourceHelper) {
        super(systemTypeService, repository, predicateProcessor, calculatePaymentProcessor, paymentGroupService, aggregateAccountSettingService, paymentStatusService, paymentService, messageResourceHelper);
    }

    @Override
    protected Class<CustomerClubPaymentGroupCreateCommand> getCommandClass() {
        return CustomerClubPaymentGroupCreateCommand.class;
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }


    @Override
    protected void validate(CustomerClubPaymentGroupCreateCommand command) {
        super.validate(command);

        if (command.getPaymentMode() == null) {
            throw new BadRequestException("payment.mode.must.not.be.empty");
        }

        if (command.getPaymentSource() == null) {
            throw new BadRequestException("payment.source.must.not.be.empty");
        }

    }
}
