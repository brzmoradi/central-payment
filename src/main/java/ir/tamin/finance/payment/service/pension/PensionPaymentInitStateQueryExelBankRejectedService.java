package ir.tamin.finance.payment.service.pension;

import ir.tamin.finance.payment.dto.file.exel.BankRejectedPensionPaymentToExelReportDTO;
import ir.tamin.finance.payment.dto.payment.PensionPaymentResult;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.service.SystemTypeService;
import ir.tamin.finance.payment.service.abstraction.QueryBankRejectedPaymentInitStateService;
import ir.tamin.finance.payment.service.abstraction.impl.QueryExelBankRejectedPaymentInitStateServiceImpl;
import ir.tamin.finance.payment.service.processor.BankRejectedPensionPaymentInitStateMapperProcessor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class PensionPaymentInitStateQueryExelBankRejectedService extends QueryExelBankRejectedPaymentInitStateServiceImpl<PensionPaymentResult, BankRejectedPensionPaymentToExelReportDTO> {
    public PensionPaymentInitStateQueryExelBankRejectedService(@Qualifier("queryBankRejectedPensionPaymentInitStateService") QueryBankRejectedPaymentInitStateService<PensionPaymentResult> queryBankRejectedPaymentInitStateService,
                                                               BankRejectedPensionPaymentInitStateMapperProcessor<PensionPaymentResult, BankRejectedPensionPaymentToExelReportDTO> mapperProcessor,
                                                               SystemTypeService systemTypeService) {
        super(queryBankRejectedPaymentInitStateService, mapperProcessor, systemTypeService);
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }
}
