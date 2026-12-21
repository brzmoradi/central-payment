package ir.tamin.finance.payment.service.predicate.resolver.impl;

import com.querydsl.core.types.dsl.BooleanExpression;
import ir.tamin.finance.payment.dto.customerclub.CustomerClubPaymentGroupCreateCommand;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.repository.predicate.CustomerClubPaymentBooleanExpressionBuilder;
import ir.tamin.finance.payment.service.predicate.resolver.PaymentGroupCreatePredicateResolver;
import org.springframework.stereotype.Component;

@Component
public class CustomerClubPaymentGroupCreatePredicateResolverImpl implements PaymentGroupCreatePredicateResolver<CustomerClubPaymentGroupCreateCommand> {

    @Override
    public BooleanExpression toPredicate(CustomerClubPaymentGroupCreateCommand command, Integer systemId) {
        if (command == null) {
            throw new BadRequestException("customer.club.payment.group.create.command.not.be.null");
        }
        return CustomerClubPaymentBooleanExpressionBuilder
                .from(systemId)
                .banks(command.getBankIds())
                .effectiveDateBetween(command.getFromPersianDate(), command.getToPersianDate())
                .applicationType(command.getApplicationType())
                .lastName(command.getLastName())
                .firstName(command.getFirstName())
                .storeId(command.getStoreId())
                .nationalCode(command.getNationalCode())
                .amountLimitation(command.getAmountLimitation())
                .build();
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.CUSTOMER_CLUB;
    }

    @Override
    public Class<CustomerClubPaymentGroupCreateCommand> getCommandType() {
        return CustomerClubPaymentGroupCreateCommand.class;
    }
}
