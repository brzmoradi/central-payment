package ir.tamin.finance.payment.service.customerclub;

import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.service.SystemTypePaymentModeService;
import ir.tamin.finance.payment.service.abstraction.impl.SystemTypePaymentModeAbstractServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class CustomerClubSystemTypePaymentModeService extends SystemTypePaymentModeAbstractServiceImpl {

    public CustomerClubSystemTypePaymentModeService(SystemTypePaymentModeService systemTypePaymentModeService) {
        super(systemTypePaymentModeService);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }
}
