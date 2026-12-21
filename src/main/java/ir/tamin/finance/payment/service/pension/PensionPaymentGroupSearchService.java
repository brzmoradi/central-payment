package ir.tamin.finance.payment.service.pension;

import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.mapper.PaymentGroupMapper;
import ir.tamin.finance.payment.repository.PaymentGroupNativeRepository;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.abstraction.impl.PaymentGroupSearchServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class PensionPaymentGroupSearchService extends PaymentGroupSearchServiceImpl {

    public PensionPaymentGroupSearchService(PaymentGroupNativeRepository repository, PaymentGroupMapper mapper, SystemTypeService systemTypeService) {
        super(repository, mapper, systemTypeService);
    }

    @Override
    protected SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }
}
