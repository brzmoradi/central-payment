package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.PaymentSourceResult;
import ir.tamin.finance.payment.enums.PaymentSourceEnum;

public interface PaymentSourceService {

    PagedResult<PaymentSourceResult> getAll();

    PaymentSourceResult get(PaymentSourceEnum paymentSource);

}
