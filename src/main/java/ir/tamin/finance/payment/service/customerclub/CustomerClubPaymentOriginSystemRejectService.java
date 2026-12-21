package ir.tamin.finance.payment.service.customerclub;

import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.repository.payment.PaymentSpecificReferenceGetRepository;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.abstraction.impl.OriginSystemPaymentRejectAbstractAbstractServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class CustomerClubPaymentOriginSystemRejectService extends OriginSystemPaymentRejectAbstractAbstractServiceImpl {
    public CustomerClubPaymentOriginSystemRejectService(CustomerClubRejectedPaymentService rejectedPaymentService, PaymentSpecificReferenceGetRepository paymentSpecificReferenceGetRepository, SystemTypeService systemTypeService) {
        super(rejectedPaymentService, paymentSpecificReferenceGetRepository, systemTypeService);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }
}
