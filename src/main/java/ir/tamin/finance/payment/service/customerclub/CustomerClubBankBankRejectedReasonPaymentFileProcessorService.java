package ir.tamin.finance.payment.service.customerclub;

import ir.tamin.finance.payment.dto.payment.PensionPaymentResult;
import ir.tamin.finance.payment.dto.payment.customerclub.CustomerClubPaymentResult;
import ir.tamin.finance.payment.entity.PensionPaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.mapper.group.processor.PaymentResultMapperResolverProcessor;
import ir.tamin.finance.payment.repository.payment.group.ListCalculatePaymentGroupRepository;
import ir.tamin.finance.payment.service.PaymentGroupCalculatorService;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.RemovePaymentService;
import ir.tamin.finance.payment.service.group.abstraction.BankRejectedPaymentFileProcessorServiceImpl;
import ir.tamin.finance.payment.service.processor.RejectedPaymentServiceProcessor;
import org.springframework.stereotype.Service;

@Service
public class CustomerClubBankBankRejectedReasonPaymentFileProcessorService extends BankRejectedPaymentFileProcessorServiceImpl<PensionPaymentEntity, CustomerClubPaymentResult> {


    public CustomerClubBankBankRejectedReasonPaymentFileProcessorService(PaymentResultMapperResolverProcessor<PensionPaymentEntity, CustomerClubPaymentResult> mapperResolverProcessor, ListCalculatePaymentGroupRepository<PensionPaymentEntity> repository, PaymentGroupService paymentGroupService, RejectedPaymentServiceProcessor rejectedPaymentServiceProcessor) {
        super(mapperResolverProcessor, repository, paymentGroupService, rejectedPaymentServiceProcessor);
    }

    @Override
    protected SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }
}
