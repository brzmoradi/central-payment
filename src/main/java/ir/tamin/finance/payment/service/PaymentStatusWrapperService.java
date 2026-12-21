package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.PaymentStatusWrapperResult;
import ir.tamin.finance.payment.enums.PaymentStatus;

public interface PaymentStatusWrapperService {
    PaymentStatusWrapperResult get(PaymentStatus paymentStatus);

    PagedResult<PaymentStatusWrapperResult> getAll();
}
