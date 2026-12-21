package ir.tamin.finance.payment.service.pension;

import ir.tamin.finance.payment.dto.payment.PensionPaymentResult;
import ir.tamin.finance.payment.entity.PensionPaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.mapper.group.processor.PaymentResultMapperResolverProcessor;
import ir.tamin.finance.payment.repository.payment.PaymentReferenceGetRepository;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.abstraction.impl.PaymentReferenceGetAbstractServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class PensionPaymentReferenceGetService extends PaymentReferenceGetAbstractServiceImpl<PensionPaymentEntity, PensionPaymentResult> {
    public PensionPaymentReferenceGetService(PaymentReferenceGetRepository<PensionPaymentEntity> repository,
                                             SystemTypeService systemTypeService,
                                             PaymentResultMapperResolverProcessor<PensionPaymentEntity, PensionPaymentResult> mapperResolver) {
        super(repository, systemTypeService, mapperResolver);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }
}
