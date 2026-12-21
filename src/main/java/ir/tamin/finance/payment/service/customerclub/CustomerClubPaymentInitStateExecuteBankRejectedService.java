package ir.tamin.finance.payment.service.customerclub;

import ir.tamin.finance.payment.dto.payment.customerclub.CustomerClubPaymentResult;
import ir.tamin.finance.payment.dto.rejectedpayment.CustomerClubRejectedPaymentResult;
import ir.tamin.finance.payment.entity.CustomerClubPaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.mapper.group.processor.PaymentResultMapperResolverProcessor;
import ir.tamin.finance.payment.repository.PaymentRetrieveRepository;
import ir.tamin.finance.payment.service.RejectedPaymentService;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.abstraction.impl.ExecuteBankRejectedPaymentInitStateServiceImpl;
import ir.tamin.finance.payment.service.processor.RejectedPaymentServiceProcessor;
import org.springframework.stereotype.Service;

@Service
public class CustomerClubPaymentInitStateExecuteBankRejectedService extends ExecuteBankRejectedPaymentInitStateServiceImpl<CustomerClubPaymentEntity, CustomerClubPaymentResult> {

    public CustomerClubPaymentInitStateExecuteBankRejectedService(PaymentRetrieveRepository<CustomerClubPaymentEntity> paymentRetrieveRepository, PaymentResultMapperResolverProcessor<CustomerClubPaymentEntity, CustomerClubPaymentResult> paymentMapper, SystemTypeService systemTypeService, RejectedPaymentService<CustomerClubRejectedPaymentResult> rejectedPaymentService, RejectedPaymentServiceProcessor rejectedPaymentServiceProcessor) {
        super(paymentRetrieveRepository, paymentMapper, systemTypeService, rejectedPaymentService,rejectedPaymentServiceProcessor);
    }

    @Override
    protected SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }
}
