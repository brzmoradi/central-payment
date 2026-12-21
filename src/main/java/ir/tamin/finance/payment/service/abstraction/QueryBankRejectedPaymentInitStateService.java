package ir.tamin.finance.payment.service.abstraction;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.bank.QueryBankRejectedPaymentInitStateCommand;
import ir.tamin.finance.payment.dto.payment.PaymentResult;

public interface QueryBankRejectedPaymentInitStateService<R extends PaymentResult> {
    PagedResult<R> query(QueryBankRejectedPaymentInitStateCommand command);
}
