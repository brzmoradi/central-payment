package ir.tamin.finance.payment.mapper.file.BankRejectedPaymentInitState;

import ir.tamin.finance.payment.dto.payment.PaymentResult;
import ir.tamin.finance.payment.enums.SystemTypeEnum;

public interface BankRejectedPaymentInitStateMapper<R extends PaymentResult, T> {

    T map(R result);

    SystemTypeEnum getSystemType();

}
