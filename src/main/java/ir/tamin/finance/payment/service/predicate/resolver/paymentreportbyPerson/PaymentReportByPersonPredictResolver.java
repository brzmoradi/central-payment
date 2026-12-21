package ir.tamin.finance.payment.service.predicate.resolver.paymentreportbyPerson;

import com.querydsl.core.types.dsl.BooleanExpression;
import ir.tamin.finance.payment.dto.payment.PaymentReportByPersonCommand;
import ir.tamin.finance.payment.enums.SystemTypeEnum;

public interface PaymentReportByPersonPredictResolver<T extends PaymentReportByPersonCommand> {

    BooleanExpression toPredicate(T command, Integer systemId);

    SystemTypeEnum getSystemType();
}
