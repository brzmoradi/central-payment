package ir.tamin.finance.payment.service.predicate.resolver;

import com.querydsl.core.types.dsl.BooleanExpression;
import ir.tamin.finance.payment.dto.createlist.PaymentGroupCreateCommand;
import ir.tamin.finance.payment.enums.SystemTypeEnum;

public interface PaymentGroupCreatePredicateResolver<T extends PaymentGroupCreateCommand> {
    BooleanExpression toPredicate(T command, Integer systemId);

    SystemTypeEnum getSystemType();

    Class<T> getCommandType();
}
