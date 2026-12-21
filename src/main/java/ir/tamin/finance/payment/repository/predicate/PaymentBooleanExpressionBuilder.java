package ir.tamin.finance.payment.repository.predicate;

import com.querydsl.core.types.dsl.BooleanExpression;
import ir.tamin.finance.payment.dto.createlist.AmountLimitationCommand;
import ir.tamin.finance.payment.entity.QChequeEntity;
import ir.tamin.finance.payment.entity.QPaymentEntity;
import ir.tamin.finance.payment.entity.QPaymentGroupDetailEntity;
import ir.tamin.finance.payment.entity.QPaymentGroupEntity;
import ir.tamin.finance.payment.enums.PaymentSourceEnum;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.exception.BadRequestException;
import org.springframework.util.CollectionUtils;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

public class PaymentBooleanExpressionBuilder<T extends PaymentBooleanExpressionBuilder<T>> {

    private final QPaymentEntity qPaymentEntity;

    private BooleanExpression booleanExpression;

    protected PaymentBooleanExpressionBuilder(QPaymentEntity qPaymentEntity, Integer systemId) {
        if (systemId == null) {
            throw new BadRequestException("system.is.required");
        }
        this.qPaymentEntity = qPaymentEntity;
        this.booleanExpression = qPaymentEntity.referencedPayment.system.id.eq(systemId);
    }

    @SuppressWarnings("unchecked")
    protected T self() {
        return (T) this;
    }

    public T and(BooleanExpression newCondition) {
        if (newCondition != null) {
            booleanExpression = booleanExpression.and(newCondition);
        }
        return self();
    }

    public T or(BooleanExpression newCondition) {
        if (newCondition != null) {
            booleanExpression = booleanExpression.or(newCondition);
        }
        return self();
    }

    public T banks(Collection<Integer> bankIds) {
        if (!CollectionUtils.isEmpty(bankIds)) {
            and(qPaymentEntity.referencedPayment.bank.id.in(bankIds));
        }
        return self();
    }

    public T OptionalBanks(List<Integer> bankIds) {
        if (Objects.nonNull(bankIds) && !CollectionUtils.isEmpty(bankIds)) {
            and(qPaymentEntity.referencedPayment.bank.id.in(bankIds));
        }
        return self();
    }

    public T subSystems(Collection<Integer> subSystemIds) {
        if (!CollectionUtils.isEmpty(subSystemIds)) {
            and(qPaymentEntity.referencedPayment.subSystem.id.in(subSystemIds));
        }
        return self();
    }

    public T periodDateBetween(Integer from, Integer to) {
        if (Objects.nonNull(from) && Objects.nonNull(to)) {
            and(qPaymentEntity.periodPersianMonthDate.between(from, to));
        }

        return self();
    }

    public T chequeNumber(String chequeNumber) {
        if (Objects.nonNull(chequeNumber)) {
            QPaymentGroupDetailEntity groupDetail = QPaymentGroupDetailEntity.paymentGroupDetailEntity;
            QPaymentGroupEntity paymentGroup = QPaymentGroupEntity.paymentGroupEntity;
            QChequeEntity cheque = QChequeEntity.chequeEntity;

            and(qPaymentEntity.groupDetail.eq(groupDetail)
                    .and(groupDetail.paymentGroup.eq(paymentGroup))
                    .and(paymentGroup.cheque.eq(cheque))
                    .and(cheque.chequeNumber.eq(chequeNumber)));
        }
        return self();
    }

    public T chequeDateBetween(LocalDate payFromDate, LocalDate payToDate) {
        if (Objects.nonNull(payFromDate) && Objects.nonNull(payToDate)) {
            QPaymentGroupDetailEntity groupDetail = QPaymentGroupDetailEntity.paymentGroupDetailEntity;
            QPaymentGroupEntity paymentGroup = QPaymentGroupEntity.paymentGroupEntity;
            QChequeEntity cheque = QChequeEntity.chequeEntity;

            and(qPaymentEntity.groupDetail.eq(groupDetail)
                    .and(groupDetail.paymentGroup.eq(paymentGroup))
                    .and(paymentGroup.cheque.eq(cheque))
                    .and(cheque.chequeDate.between(payFromDate, payToDate)));
        }
        return self();
    }

    public T lastStatus(PaymentStatus paymentStatus) {
        if (Objects.nonNull(paymentStatus)) {
            and(qPaymentEntity.lastStatus.eq(paymentStatus));
        }
        return self();
    }

    public T amountBetween(Long fromAmount, Long toAmount) {
        if (Objects.nonNull(fromAmount) && Objects.nonNull(toAmount)) {
            and(qPaymentEntity.amount.between(fromAmount, toAmount));
        }
        return self();
    }

    public T referenceId(String referenceId) {
        if (Objects.nonNull(referenceId)) {
            and(qPaymentEntity.referenceId.eq(referenceId));
        }
        return self();
    }

    public T insuranceNumber(String insuranceNumber) {
        if (Objects.nonNull(insuranceNumber)) {
            and(qPaymentEntity.insuranceNumber.eq(insuranceNumber));
        }
        return self();
    }

    public T nationalCode(String nationalCode) {
        if (Objects.nonNull(nationalCode)) {
            and(qPaymentEntity.nationalCode.eq(nationalCode));
        }
        return self();
    }

    public T alphabetCodes(Collection<Integer> alphabetCodes) {
        if (!CollectionUtils.isEmpty(alphabetCodes)) {
            and(qPaymentEntity.alphabetCode.in(alphabetCodes));
        }
        return self();
    }


    public T effectiveDateBetween(Integer from, Integer to) {
        if (from == null || to == null) {
            throw new BadRequestException("payment.group.command.date.required");
        }
        and(qPaymentEntity.effectivePersianDate.between(from, to));
        return self();
    }


    public T paymentSource(PaymentSourceEnum paymentSource) {
        if (paymentSource != null) {
            and(qPaymentEntity.paymentSource.eq(paymentSource));
        }
        return self();
    }

    public T amountLimitation(AmountLimitationCommand command){
        if (command==null){
            return self();
        }

        if (command.getMaxAmountLimit()!=null){
            and(qPaymentEntity.amount.loe(command.getMaxAmountLimit()));
        }

        if (command.getMinAmountLimit()!=null){
            and(qPaymentEntity.amount.goe(command.getMinAmountLimit()));
        }
        return self();
    }

    public BooleanExpression build() {
        return booleanExpression;
    }

    public static PaymentBooleanExpressionBuilder from(QPaymentEntity q, Integer systemId) {
        return new PaymentBooleanExpressionBuilder(q, systemId);
    }

}
