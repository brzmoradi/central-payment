package ir.tamin.finance.payment.service.abstraction;

import ir.tamin.finance.payment.dto.bank.ExecuteBankRejectedPaymentInitStateCommand;
import ir.tamin.finance.payment.dto.bank.QueryBankRejectedPaymentInitStateCommand;
import ir.tamin.finance.payment.dto.payment.PaymentResult;
import ir.tamin.finance.payment.entity.PaymentEntity;

public interface ExecuteBankRejectedPaymentInitStateService<E extends PaymentEntity, R extends PaymentResult> {

    void execute(ExecuteBankRejectedPaymentInitStateCommand command);

}
