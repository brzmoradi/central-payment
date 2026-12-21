package ir.tamin.finance.payment.service.group;

import ir.tamin.finance.payment.dto.payment.PensionPaymentResult;
import ir.tamin.finance.payment.entity.PensionPaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.mapper.group.processor.PaymentResultMapperResolverProcessor;
import ir.tamin.finance.payment.repository.payment.group.ListCalculatePaymentGroupRepository;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.group.abstraction.BankRejectedPaymentFileProcessorServiceImpl;
import ir.tamin.finance.payment.service.processor.RejectedPaymentServiceProcessor;
import org.springframework.stereotype.Service;

@Service
public class BankBankRejectedReasonPensionPaymentFileProcessorService extends BankRejectedPaymentFileProcessorServiceImpl<PensionPaymentEntity, PensionPaymentResult> {


    public BankBankRejectedReasonPensionPaymentFileProcessorService(PaymentResultMapperResolverProcessor<PensionPaymentEntity, PensionPaymentResult> mapperResolverProcessor, ListCalculatePaymentGroupRepository<PensionPaymentEntity> repository, PaymentGroupService paymentGroupService, RejectedPaymentServiceProcessor rejectedPaymentServiceProcessor) {
        super(mapperResolverProcessor, repository, paymentGroupService, rejectedPaymentServiceProcessor);
    }

    @Override
    protected SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }
}
