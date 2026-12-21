package ir.tamin.finance.payment.service.customerclub;

import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.abstraction.impl.GenerateFilePaymentGroupAbstractServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class CustomerClubGenerateFilePaymentGroupService extends GenerateFilePaymentGroupAbstractServiceImpl {


    public CustomerClubGenerateFilePaymentGroupService(PaymentGroupService paymentGroupService, CustomerClubPaymentGroupExportService customerClubPaymentGroupExportService) {
        super(paymentGroupService, customerClubPaymentGroupExportService);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }
}
