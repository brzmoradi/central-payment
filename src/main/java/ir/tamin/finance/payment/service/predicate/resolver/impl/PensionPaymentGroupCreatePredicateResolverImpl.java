package ir.tamin.finance.payment.service.predicate.resolver.impl;

import com.querydsl.core.types.dsl.BooleanExpression;
import ir.tamin.finance.payment.dto.createlist.PensionPaymentGroupCreateCommand;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.repository.predicate.PensionPaymentBooleanExpressionBuilder;
import ir.tamin.finance.payment.service.predicate.resolver.PaymentGroupCreatePredicateResolver;
import org.springframework.stereotype.Component;

@Component
public class PensionPaymentGroupCreatePredicateResolverImpl implements PaymentGroupCreatePredicateResolver<PensionPaymentGroupCreateCommand> {

    @Override
    public BooleanExpression toPredicate(PensionPaymentGroupCreateCommand command, Integer systemId) {
        if (command == null) {
            throw new BadRequestException("pension.payment.group.create.command.not.be.null");
        }

        return PensionPaymentBooleanExpressionBuilder
                .from(systemId)
                .banks(command.getBankIds())
                .alphabetCodes(command.getAlphabetCodes())
                .effectiveDateBetween(command.getFromPersianDate(), command.getToPersianDate())
                .subSystems(command.getSubSystemIds())
                .amountLimitation(command.getAmountLimitation())
                .paymentSource(command.getPaymentSource())
                .postponeStartPersianMonthDate(command.getPostponeStartPaymentPersianMonthDate())
                .postponeEndPersianMonthDate(command.getPostponeEndPaymentPersianMonthDate())
                .coworker(command.getCoworker())
                .build();
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }

    @Override
    public Class<PensionPaymentGroupCreateCommand> getCommandType() {
        return PensionPaymentGroupCreateCommand.class;
    }
}
