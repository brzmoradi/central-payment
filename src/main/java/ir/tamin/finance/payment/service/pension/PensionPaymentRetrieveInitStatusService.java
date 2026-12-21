package ir.tamin.finance.payment.service.pension;

import ir.tamin.finance.payment.dto.payment.PensionPaymentResult;
import ir.tamin.finance.payment.entity.PensionPaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.mapper.group.processor.PaymentResultMapperResolverProcessor;
import ir.tamin.finance.payment.repository.PaymentRetrieveRepository;
import ir.tamin.finance.payment.repository.payment.PaymentTableResolverProcessor;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.abstraction.impl.PaymentRetrieveInitStatusServiceImpl;
import ir.tamin.finance.payment.util.filter.JalaliDateFilterValidator;
import org.springframework.stereotype.Service;

@Service
public class PensionPaymentRetrieveInitStatusService extends PaymentRetrieveInitStatusServiceImpl<PensionPaymentEntity, PensionPaymentResult> {
    public PensionPaymentRetrieveInitStatusService(SystemTypeService systemTypeService,
                                                   PaymentResultMapperResolverProcessor<PensionPaymentEntity, PensionPaymentResult> mapperResolver,
                                                   PaymentRetrieveRepository<PensionPaymentEntity> paymentRetrieveRepository,
                                                   PaymentTableResolverProcessor<PensionPaymentEntity> resolverProcessor) {

        super(systemTypeService, mapperResolver, paymentRetrieveRepository, resolverProcessor);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }

    @Override
    protected JalaliDateFilterValidator.DateField getDateFieldForValidate() {
        return JalaliDateFilterValidator.DateField.PERIOD_DATE;
    }
}
