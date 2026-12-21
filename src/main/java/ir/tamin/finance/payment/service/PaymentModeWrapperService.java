package ir.tamin.finance.payment.service;


import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.PaymentModeResult;
import ir.tamin.finance.payment.enums.PaymentMode;

public interface PaymentModeWrapperService {

    PagedResult<PaymentModeResult> getAll();

    PaymentModeResult get(PaymentMode paymentMode);
}
