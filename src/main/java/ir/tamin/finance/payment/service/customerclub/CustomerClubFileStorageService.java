package ir.tamin.finance.payment.service.customerclub;

import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.mapper.FileStorageMapper;
import ir.tamin.finance.payment.repository.FileStorageRepository;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.abstraction.impl.FileStorageAbstractServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class CustomerClubFileStorageService extends FileStorageAbstractServiceImpl {

    public CustomerClubFileStorageService(FileStorageRepository fileStorageRepository, FileStorageMapper fileStorageMapper, PaymentGroupService paymentGroupService) {
        super(fileStorageRepository, fileStorageMapper, paymentGroupService);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }
}
