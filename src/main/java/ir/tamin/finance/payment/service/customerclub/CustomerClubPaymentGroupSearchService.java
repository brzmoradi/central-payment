package ir.tamin.finance.payment.service.customerclub;

import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.mapper.PaymentGroupMapper;
import ir.tamin.finance.payment.repository.PaymentGroupNativeRepository;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.abstraction.impl.PaymentGroupSearchServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class CustomerClubPaymentGroupSearchService extends PaymentGroupSearchServiceImpl {

    public CustomerClubPaymentGroupSearchService(PaymentGroupNativeRepository repository, PaymentGroupMapper mapper, SystemTypeService systemTypeService) {
        super(repository, mapper, systemTypeService);
    }

    @Override
    protected SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }
}
