package ir.tamin.finance.payment.service.customerclub;

import ir.tamin.finance.payment.dto.payment.customerclub.CustomerClubPaymentResult;
import ir.tamin.finance.payment.entity.CustomerClubPaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.mapper.group.processor.PaymentResultMapperResolverProcessor;
import ir.tamin.finance.payment.repository.PaymentRetrieveRepository;
import ir.tamin.finance.payment.repository.payment.PaymentTableResolverProcessor;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.abstraction.impl.PaymentRetrieveInitStatusServiceImpl;
import ir.tamin.finance.payment.util.filter.JalaliDateFilterValidator;
import org.springframework.stereotype.Service;

@Service
public class CustomerClubPaymentRetrieveInitStatusService extends PaymentRetrieveInitStatusServiceImpl<CustomerClubPaymentEntity, CustomerClubPaymentResult> {
    public CustomerClubPaymentRetrieveInitStatusService(SystemTypeService systemTypeService,
                                                        PaymentResultMapperResolverProcessor<CustomerClubPaymentEntity, CustomerClubPaymentResult> mapperResolver,
                                                        PaymentRetrieveRepository<CustomerClubPaymentEntity> paymentRetrieveRepository,
                                                        PaymentTableResolverProcessor<CustomerClubPaymentEntity> resolverProcessor) {

        super(systemTypeService, mapperResolver, paymentRetrieveRepository, resolverProcessor);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }

    @Override
    protected JalaliDateFilterValidator.DateField getDateFieldForValidate() {
        return JalaliDateFilterValidator.DateField.PERIOD_DATE;
    }

}
