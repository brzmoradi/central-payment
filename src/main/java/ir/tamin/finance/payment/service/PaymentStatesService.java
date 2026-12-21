package ir.tamin.finance.payment.service;

import com.querydsl.jpa.impl.JPAQuery;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.state.CreatePaymentStatesBuCmd;
import ir.tamin.finance.payment.dto.payment.state.CreatePaymentStatesCmd;
import ir.tamin.finance.payment.dto.payment.state.PaymentStatesResult;

public interface PaymentStatesService {
    PaymentStatesResult setState(CreatePaymentStatesCmd createPaymentStatesCmd);

    long insertState(JPAQuery<Long> selectedPaymentIds, CreatePaymentStatesBuCmd createPaymentStatesCmd);

    PagedResult<PaymentStatesResult> getPaymentStates(Long paymentId);

}
