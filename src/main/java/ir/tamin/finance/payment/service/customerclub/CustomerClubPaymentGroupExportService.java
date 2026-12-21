package ir.tamin.finance.payment.service.customerclub;

import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.service.FileStorageService;
import ir.tamin.finance.payment.service.abstraction.impl.PaymentGroupExportAbstractServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class CustomerClubPaymentGroupExportService extends PaymentGroupExportAbstractServiceImpl {


    public CustomerClubPaymentGroupExportService(CustomerClubGenerateAndSaveFileService customerClubGenerateAndSaveFileService, FileStorageService fileStorageService) {
        super(customerClubGenerateAndSaveFileService, fileStorageService);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }
}
