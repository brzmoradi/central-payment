package ir.tamin.finance.payment.service.abstraction;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.payment.CalculatePaymentWithPredicateResult;

public interface PaymentRetrieveInitStatusService<R> {
    PagedResult<R> retrieveInitPayments(PagedCommand pagedCommand);

    CalculatePaymentWithPredicateResult calculatePaymentWithPredicate(PagedCommand pagedCommand);

}
