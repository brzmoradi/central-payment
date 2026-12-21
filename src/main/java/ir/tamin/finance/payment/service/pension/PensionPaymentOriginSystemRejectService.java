package ir.tamin.finance.payment.service.pension;

import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.repository.payment.PaymentSpecificReferenceGetRepository;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.abstraction.impl.OriginSystemPaymentRejectAbstractAbstractServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class PensionPaymentOriginSystemRejectService extends OriginSystemPaymentRejectAbstractAbstractServiceImpl {
    public PensionPaymentOriginSystemRejectService(PensionRejectedPaymentService rejectedPaymentService, PaymentSpecificReferenceGetRepository paymentSpecificReferenceGetRepository, SystemTypeService systemTypeService) {
        super(rejectedPaymentService, paymentSpecificReferenceGetRepository, systemTypeService);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }
}
