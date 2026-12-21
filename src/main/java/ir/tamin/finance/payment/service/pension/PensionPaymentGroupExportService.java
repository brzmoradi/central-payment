package ir.tamin.finance.payment.service.pension;

import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.service.FileStorageService;
import ir.tamin.finance.payment.service.abstraction.impl.PaymentGroupExportAbstractServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class PensionPaymentGroupExportService extends PaymentGroupExportAbstractServiceImpl {


    public PensionPaymentGroupExportService(PensionGenerateAndSaveFileService pensionGenerateAndSaveFileService, FileStorageService fileStorageService) {
        super(pensionGenerateAndSaveFileService, fileStorageService);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }
}
