package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.dto.payment.SetPaymentStateWithLastStatusCommand;
import ir.tamin.finance.payment.dto.payment.UpdatePaymentStatusCommand;

public interface PaymentStatusService {

    long updatePaymentStatusByPaymentGroup(UpdatePaymentStatusCommand updatePaymentStatusCommand);
    long setPaymentStateByPaymentGroupId(SetPaymentStateWithLastStatusCommand command);
}
