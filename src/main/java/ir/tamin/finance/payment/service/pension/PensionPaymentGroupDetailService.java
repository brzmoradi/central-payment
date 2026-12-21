package ir.tamin.finance.payment.service.pension;

import ir.tamin.finance.payment.dto.payment.PensionPaymentResult;
import ir.tamin.finance.payment.entity.PensionPaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.mapper.group.processor.PaymentResultMapperResolverProcessor;
import ir.tamin.finance.payment.repository.payment.group.ListCalculatePaymentGroupRepository;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.group.abstraction.PaymentDetailGroupServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class PensionPaymentGroupDetailService extends PaymentDetailGroupServiceImpl<PensionPaymentResult, PensionPaymentEntity> {
    public PensionPaymentGroupDetailService(ListCalculatePaymentGroupRepository<PensionPaymentEntity> repository,
                                            PaymentResultMapperResolverProcessor<PensionPaymentEntity, PensionPaymentResult> mapperResolverProcessor,
                                            PaymentGroupService paymentGroupService) {
        super(repository, mapperResolverProcessor, paymentGroupService);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }
}
