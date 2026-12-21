package ir.tamin.finance.payment.service.group.abstraction;

import ir.tamin.finance.payment.dto.createlist.PaymentGroupCreateCommand;
import ir.tamin.finance.payment.enums.SystemTypeEnum;

public interface CreatePaymentGroupDetailService<C extends PaymentGroupCreateCommand> {

    void createList(C command, Integer systemId);

    SystemTypeEnum getSystemType();
}
