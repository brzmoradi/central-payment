package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.PaymentGroupStatusWrapperResult;
import ir.tamin.finance.payment.enums.PaymentGroupStatus;

public interface PaymentGroupStatusWrapperService {
    PaymentGroupStatusWrapperResult get(PaymentGroupStatus paymentGroupStatus);

    PagedResult<PaymentGroupStatusWrapperResult> getAll();
}
