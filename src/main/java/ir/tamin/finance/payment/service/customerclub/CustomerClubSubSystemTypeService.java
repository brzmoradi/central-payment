package ir.tamin.finance.payment.service.customerclub;

import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.service.SubSystemTypeService;
import ir.tamin.finance.payment.service.abstraction.impl.SubSystemTypeAbstractServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class CustomerClubSubSystemTypeService extends SubSystemTypeAbstractServiceImpl {

    public CustomerClubSubSystemTypeService(SubSystemTypeService subSystemTypeService) {
        super(subSystemTypeService);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }
}
