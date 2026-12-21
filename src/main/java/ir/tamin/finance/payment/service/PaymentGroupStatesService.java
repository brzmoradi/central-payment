package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.dto.payment.group.CreatePaymentGroupStatusCommand;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupStatesResult;

public interface PaymentGroupStatesService {

    PaymentGroupStatesResult createPaymentGroupState(CreatePaymentGroupStatusCommand createPaymentGroupStatusCommand);
}
