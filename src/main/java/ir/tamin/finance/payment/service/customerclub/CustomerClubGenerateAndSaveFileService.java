package ir.tamin.finance.payment.service.customerclub;

import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.mapper.QueryPaymentsConditionForCreateFileMapper;
import ir.tamin.finance.payment.repository.PaymentAggregatedQueryFileBankRepository;
import ir.tamin.finance.payment.repository.PaymentQueryFileBankRepository;
import ir.tamin.finance.payment.service.BankService;
import ir.tamin.finance.payment.service.PaymentGroupNationalityCountService;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.abstraction.impl.GenerateAndSaveFileAbstractServiceImpl;
import ir.tamin.finance.payment.service.file.BankFileStrategyFactory;
import org.springframework.stereotype.Service;

@Service
public class CustomerClubGenerateAndSaveFileService extends GenerateAndSaveFileAbstractServiceImpl {

    public CustomerClubGenerateAndSaveFileService(BankFileStrategyFactory bankFileStrategyFactory, PaymentGroupService paymentGroupService, PaymentQueryFileBankRepository repository, PaymentAggregatedQueryFileBankRepository aggregatedQueryFileBankRepository, CustomerClubCalculatePaymentGroupForPaymentFileService customerClubCalculatePaymentGroupForPaymentFileService, PaymentGroupNationalityCountService paymentGroupNationalityCountService, BankService bansService, SystemTypeService systemTypeService, QueryPaymentsConditionForCreateFileMapper queryPaymentsConditionForCreateFileMapper) {
        super(bankFileStrategyFactory, paymentGroupService, repository, aggregatedQueryFileBankRepository, customerClubCalculatePaymentGroupForPaymentFileService, paymentGroupNationalityCountService, bansService, systemTypeService, queryPaymentsConditionForCreateFileMapper);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }
}
