package ir.tamin.finance.payment.service.pension;

import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.service.SubSystemTypeService;
import ir.tamin.finance.payment.service.abstraction.impl.SubSystemTypeAbstractServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class PensionSubSystemTypeService extends SubSystemTypeAbstractServiceImpl {

    public PensionSubSystemTypeService(SubSystemTypeService subSystemTypeService) {
        super(subSystemTypeService);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }
}
