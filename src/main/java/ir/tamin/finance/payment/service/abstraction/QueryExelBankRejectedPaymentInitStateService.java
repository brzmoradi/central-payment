package ir.tamin.finance.payment.service.abstraction;

import ir.tamin.finance.payment.dto.bank.QueryBankRejectedPaymentInitStateCommand;
import ir.tamin.finance.payment.dto.file.ExelFileResult;

public interface QueryExelBankRejectedPaymentInitStateService<T> {

    ExelFileResult exelReport(QueryBankRejectedPaymentInitStateCommand command);
}
