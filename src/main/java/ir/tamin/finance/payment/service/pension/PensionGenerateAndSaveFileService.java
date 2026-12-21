package ir.tamin.finance.payment.service.pension;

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
public class PensionGenerateAndSaveFileService extends GenerateAndSaveFileAbstractServiceImpl {

    public PensionGenerateAndSaveFileService(BankFileStrategyFactory bankFileStrategyFactory, PaymentGroupService paymentGroupService, PaymentQueryFileBankRepository repository, PaymentAggregatedQueryFileBankRepository aggregatedQueryFileBankRepository, PensionCalculatePaymentGroupForPaymentFileService pensionCalculatePaymentGroupForPaymentFileService, PaymentGroupNationalityCountService paymentGroupNationalityCountService, BankService bansService, SystemTypeService systemTypeService, QueryPaymentsConditionForCreateFileMapper queryPaymentsConditionForCreateFileMapper) {
        super(bankFileStrategyFactory, paymentGroupService, repository, aggregatedQueryFileBankRepository, pensionCalculatePaymentGroupForPaymentFileService, paymentGroupNationalityCountService, bansService, systemTypeService, queryPaymentsConditionForCreateFileMapper);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }
}
