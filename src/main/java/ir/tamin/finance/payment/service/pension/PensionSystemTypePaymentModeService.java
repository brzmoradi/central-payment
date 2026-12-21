package ir.tamin.finance.payment.service.pension;

import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.service.SystemTypePaymentModeService;
import ir.tamin.finance.payment.service.abstraction.impl.SystemTypePaymentModeAbstractServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class PensionSystemTypePaymentModeService extends SystemTypePaymentModeAbstractServiceImpl {

    public PensionSystemTypePaymentModeService(SystemTypePaymentModeService systemTypePaymentModeService) {
        super(systemTypePaymentModeService);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }
}
