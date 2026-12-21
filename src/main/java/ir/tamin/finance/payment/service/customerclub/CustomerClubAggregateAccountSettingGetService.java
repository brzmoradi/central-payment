package ir.tamin.finance.payment.service.customerclub;

import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.mapper.AggregateAccountSettingMapper;
import ir.tamin.finance.payment.repository.AggregateAccountSettingRepository;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.abstraction.impl.AggregateAccountSettingAbstractGetServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class CustomerClubAggregateAccountSettingGetService extends AggregateAccountSettingAbstractGetServiceImpl {
    public CustomerClubAggregateAccountSettingGetService(AggregateAccountSettingRepository repository, AggregateAccountSettingMapper mapper, SystemTypeService systemTypeService) {
        super(repository, mapper, systemTypeService);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }
}
