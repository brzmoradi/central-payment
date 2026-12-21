package ir.tamin.finance.payment.service.predicate.resolver.paymentreportbyPerson;

import com.querydsl.core.types.dsl.BooleanExpression;
import ir.tamin.finance.payment.dto.payment.PensionPaymentReportByPersonCommand;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.repository.predicate.PensionPaymentBooleanExpressionBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import static ir.tamin.finance.payment.exception.ExceptionKeyMessages.REQUEST_BODY_INVALID_EXCEPTION;

@Component
@RequiredArgsConstructor
public class PensionPaymentReportByPersonPredicateResolver implements PaymentReportByPersonPredictResolver<PensionPaymentReportByPersonCommand> {

    @Override
    public BooleanExpression toPredicate(PensionPaymentReportByPersonCommand command, Integer systemId) {
        if (command == null) {
            throw new BadRequestException(REQUEST_BODY_INVALID_EXCEPTION);
        }

        return PensionPaymentBooleanExpressionBuilder
                .from(systemId)
                .periodDateBetween(command.getPeriodFromDate(), command.getPeriodToDate())
                .chequeDateBetween(command.getPayFromDate(), command.getPayToDate())
                .pensionerNumber(command.getPensionerNumber())
                .coworker(command.getCoworker())
                .lastStatus(command.getPaymentStatus())
                .chequeNumber(command.getChequeNumber())
                .amountBetween(command.getFromAmount(), command.getToAmount())
                .referenceId(command.getReferenceId())
                .insuranceNumber(command.getInsuranceNumber())
                .nationalCode(command.getNationalCode())
                .OptionalBanks(command.getBankIds())
                .subSystems(command.getSubSystemIds())
                .build();
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }
}
