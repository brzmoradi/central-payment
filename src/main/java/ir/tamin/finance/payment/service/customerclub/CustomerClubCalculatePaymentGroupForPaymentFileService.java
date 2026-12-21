package ir.tamin.finance.payment.service.customerclub;

import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.repository.CalculatePaymentGroupForPaymentFileRepository;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.abstraction.impl.CalculatePaymentGroupForPaymentFileAbstractServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class CustomerClubCalculatePaymentGroupForPaymentFileService extends CalculatePaymentGroupForPaymentFileAbstractServiceImpl {

    public CustomerClubCalculatePaymentGroupForPaymentFileService(CalculatePaymentGroupForPaymentFileRepository repository, SystemTypeService systemTypeService) {
        super(repository, systemTypeService);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }
}
