package ir.tamin.finance.payment.service.pension;

import ir.tamin.finance.payment.dto.payment.PensionPaymentResult;
import ir.tamin.finance.payment.dto.rejectedpayment.PensionRejectedPaymentResult;
import ir.tamin.finance.payment.entity.PensionPaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.mapper.group.processor.PaymentResultMapperResolverProcessor;
import ir.tamin.finance.payment.repository.PaymentRetrieveRepository;
import ir.tamin.finance.payment.service.RejectedPaymentService;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.abstraction.impl.ExecuteBankRejectedPaymentInitStateServiceImpl;
import ir.tamin.finance.payment.service.processor.RejectedPaymentServiceProcessor;
import org.springframework.stereotype.Service;

@Service
public class PensionPaymentInitStateExecuteBankRejectedService extends ExecuteBankRejectedPaymentInitStateServiceImpl<PensionPaymentEntity, PensionPaymentResult> {
    public PensionPaymentInitStateExecuteBankRejectedService(PaymentRetrieveRepository<PensionPaymentEntity> paymentRetrieveRepository, PaymentResultMapperResolverProcessor<PensionPaymentEntity, PensionPaymentResult> paymentMapper, SystemTypeService systemTypeService, RejectedPaymentService<PensionRejectedPaymentResult> rejectedPaymentService, RejectedPaymentServiceProcessor rejectedPaymentServiceProcessor) {
        super(paymentRetrieveRepository, paymentMapper, systemTypeService, rejectedPaymentService,rejectedPaymentServiceProcessor);
    }

    @Override
    protected SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }
}
