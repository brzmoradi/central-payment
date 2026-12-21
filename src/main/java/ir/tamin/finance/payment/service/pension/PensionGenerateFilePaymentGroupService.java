package ir.tamin.finance.payment.service.pension;

import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.service.abstraction.PaymentGroupExportAbstractService;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.abstraction.impl.GenerateFilePaymentGroupAbstractServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class PensionGenerateFilePaymentGroupService extends GenerateFilePaymentGroupAbstractServiceImpl {


    public PensionGenerateFilePaymentGroupService(PaymentGroupService paymentGroupService, PensionPaymentGroupExportService pensionPaymentGroupExportService) {
        super(paymentGroupService, pensionPaymentGroupExportService);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }
}
