package ir.tamin.finance.payment.service.customerclub;

import ir.tamin.finance.payment.dto.payment.customerclub.CustomerClubPaymentResult;
import ir.tamin.finance.payment.entity.CustomerClubPaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.mapper.group.processor.PaymentResultMapperResolverProcessor;
import ir.tamin.finance.payment.repository.payment.PaymentReferenceGetRepository;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.abstraction.impl.PaymentReferenceGetAbstractServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class CustomerClubPaymentReferenceGetService extends PaymentReferenceGetAbstractServiceImpl<CustomerClubPaymentEntity, CustomerClubPaymentResult> {
    public CustomerClubPaymentReferenceGetService(PaymentReferenceGetRepository<CustomerClubPaymentEntity> repository,
                                                  SystemTypeService systemTypeService,
                                                  PaymentResultMapperResolverProcessor<CustomerClubPaymentEntity, CustomerClubPaymentResult> mapperResolver) {
        super(repository, systemTypeService, mapperResolver);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }
}
