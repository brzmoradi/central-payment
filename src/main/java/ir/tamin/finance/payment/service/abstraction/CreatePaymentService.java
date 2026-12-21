package ir.tamin.finance.payment.service.abstraction;

import ir.tamin.finance.payment.dto.payment.PaymentCommand;

public interface CreatePaymentService<C extends PaymentCommand> {
    void create(C command);
}
