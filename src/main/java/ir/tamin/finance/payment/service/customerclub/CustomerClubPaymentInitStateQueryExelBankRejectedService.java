package ir.tamin.finance.payment.service.customerclub;

import ir.tamin.finance.payment.dto.file.exel.BankRejectedPensionPaymentToExelReportDTO;
import ir.tamin.finance.payment.dto.payment.customerclub.CustomerClubPaymentResult;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.abstraction.QueryBankRejectedPaymentInitStateService;
import ir.tamin.finance.payment.service.abstraction.impl.QueryExelBankRejectedPaymentInitStateServiceImpl;
import ir.tamin.finance.payment.service.processor.BankRejectedPensionPaymentInitStateMapperProcessor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class CustomerClubPaymentInitStateQueryExelBankRejectedService extends QueryExelBankRejectedPaymentInitStateServiceImpl<CustomerClubPaymentResult, BankRejectedPensionPaymentToExelReportDTO> {
    public CustomerClubPaymentInitStateQueryExelBankRejectedService(@Qualifier("customerClubPaymentInitStateExecuteBankRejectedService") QueryBankRejectedPaymentInitStateService<CustomerClubPaymentResult> queryBankRejectedPaymentInitStateService, BankRejectedPensionPaymentInitStateMapperProcessor<CustomerClubPaymentResult, BankRejectedPensionPaymentToExelReportDTO> mapperProcessor, SystemTypeService systemTypeService) {
        super(queryBankRejectedPaymentInitStateService, mapperProcessor, systemTypeService);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }
}
