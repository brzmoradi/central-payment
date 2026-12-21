package ir.tamin.finance.payment.service.customerclub;

import ir.tamin.finance.payment.dto.customerclub.CustomerClubPaymentGroupCreateCommand;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.mapper.PaymentGroupCreateResultMapper;
import ir.tamin.finance.payment.repository.payment.group.CalculatePaymentGroupRepository;
import ir.tamin.finance.payment.service.AlphabetService;
import ir.tamin.finance.payment.service.BankService;
import ir.tamin.finance.payment.service.SubSystemTypeService;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.TemporaryBranchService;
import ir.tamin.finance.payment.service.group.abstraction.CalculatePaymentGroupServiceImpl;
import ir.tamin.finance.payment.service.predicate.PaymentGroupCreatePredicateProcessor;
import org.springframework.stereotype.Service;

@Service
public class CustomerClubPaymentGroupCalculateService extends CalculatePaymentGroupServiceImpl<CustomerClubPaymentGroupCreateCommand> {


    public CustomerClubPaymentGroupCalculateService(CalculatePaymentGroupRepository calculatePaymentGroupRepository,
                                                    BankService bankService,
                                                    SubSystemTypeService subSystemTypeService,
                                                    AlphabetService alphabetService,
                                                    PaymentGroupCreatePredicateProcessor<CustomerClubPaymentGroupCreateCommand> predicateProcessor,
                                                    TemporaryBranchService temporaryBranchService,
                                                    PaymentGroupCreateResultMapper paymentGroupCreateResultMapper,
                                                    SystemTypeService systemTypeService,
                                                    CustomerClubAggregateAccountSettingGetService aggregateAccountSettingService) {
        super(calculatePaymentGroupRepository, bankService, subSystemTypeService, alphabetService, predicateProcessor, temporaryBranchService, paymentGroupCreateResultMapper, systemTypeService, aggregateAccountSettingService);
    }

    @Override
    protected Class<CustomerClubPaymentGroupCreateCommand> getCommandClass() {
        return CustomerClubPaymentGroupCreateCommand.class;
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }
}
