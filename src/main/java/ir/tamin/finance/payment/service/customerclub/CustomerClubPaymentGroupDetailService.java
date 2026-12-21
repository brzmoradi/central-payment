package ir.tamin.finance.payment.service.customerclub;

import ir.tamin.finance.payment.dto.payment.customerclub.CustomerClubPaymentResult;
import ir.tamin.finance.payment.entity.CustomerClubPaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.mapper.group.processor.PaymentResultMapperResolverProcessor;
import ir.tamin.finance.payment.repository.payment.group.ListCalculatePaymentGroupRepository;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.group.abstraction.PaymentDetailGroupServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class CustomerClubPaymentGroupDetailService extends PaymentDetailGroupServiceImpl<CustomerClubPaymentResult, CustomerClubPaymentEntity> {
    public CustomerClubPaymentGroupDetailService(ListCalculatePaymentGroupRepository<CustomerClubPaymentEntity> repository,
                                                 PaymentResultMapperResolverProcessor<CustomerClubPaymentEntity, CustomerClubPaymentResult> mapperResolverProcessor,
                                                 PaymentGroupService paymentGroupService) {
        super(repository, mapperResolverProcessor, paymentGroupService);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }
}
