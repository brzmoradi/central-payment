package ir.tamin.finance.payment.repository.impl;

import com.querydsl.core.types.Expression;
import com.querydsl.core.types.ExpressionUtils;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.CaseBuilder;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import ir.tamin.finance.payment.dto.bank.file.PaymentQueryBankFileDTO;
import ir.tamin.finance.payment.dto.file.QueryPaymentsConditionForCreateFileDTO;
import ir.tamin.finance.payment.dto.file.StatusAndNationalityConditionDto;
import ir.tamin.finance.payment.entity.QPaymentEntity;
import ir.tamin.finance.payment.entity.QPaymentGroupDetailEntity;
import ir.tamin.finance.payment.entity.QPensionPaymentEntity;
import ir.tamin.finance.payment.enums.NationalityEnum;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.repository.PaymentQueryFileBankRepository;
import lombok.RequiredArgsConstructor;
import org.hibernate.jpa.HibernateHints;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.stream.Stream;

@RequiredArgsConstructor
@Repository
public class PaymentQueryFileBankRepositoryImpl implements PaymentQueryFileBankRepository {

    private final JPAQueryFactory queryFactory;

    @Transactional(propagation = Propagation.MANDATORY)
    @Override
    public Stream<PaymentQueryBankFileDTO> getAsStream(SystemTypeEnum systemType, Long paymentGroupId, StatusAndNationalityConditionDto fileSelectedDTO) {
        QPaymentEntity payment = QPaymentEntity.paymentEntity;
        QPaymentGroupDetailEntity paymentGroupDetail =
                QPaymentGroupDetailEntity.paymentGroupDetailEntity;
        QPensionPaymentEntity pensionPayment =
                QPensionPaymentEntity.pensionPaymentEntity;

        Expression<String> pensionIdExpression;

        JPAQuery<?> baseQuery = queryFactory
                .from(payment)
                .join(paymentGroupDetail)
                .on(payment.id.eq(paymentGroupDetail.payment.id))
                .orderBy(payment.id.asc());

        if (systemType == SystemTypeEnum.PENSION) {

            baseQuery.leftJoin(pensionPayment)
                    .on(pensionPayment.id.eq(payment.id));

            pensionIdExpression = pensionPayment.pensionerNumber;

        } else {

            pensionIdExpression = Expressions.nullExpression(String.class);
        }

        JPAQuery<PaymentQueryBankFileDTO> query = baseQuery.select(
                Projections.bean(
                        PaymentQueryBankFileDTO.class,
                        payment.id,
                        payment.nationalCode,
                        new CaseBuilder()
                                .when(paymentGroupDetail.depositAccountNumber.isNotNull())
                                .then(paymentGroupDetail.depositAccountNumber)
                                .otherwise(payment.accountNumber)
                                .as("accountNumber"),
                        payment.firstName,
                        payment.lastName,
                        payment.amount,
                        payment.periodPersianMonthDate.as("periodPersianMonthDate"),
                        payment.alphabetCode,
                        payment.referencedPayment.branch.code.as("branchCode"),
                        payment.nationality.as("nationalityCode"),
                        ExpressionUtils.as(pensionIdExpression, "pensionerNumber")
                )
        );

        query = query.where(paymentGroupDetail.paymentGroup.id.eq(paymentGroupId));

        if (!CollectionUtils.isEmpty(fileSelectedDTO.getLastStatusIn())) {
            query.where(payment.lastStatus.in(fileSelectedDTO.getLastStatusIn()));
        }

        if (fileSelectedDTO.getNationality() != null) {
            if (fileSelectedDTO.getNationality().equals(NationalityEnum.IRANIAN)) {
                query.where(payment.nationality.eq(fileSelectedDTO.getNationality().getValue()));
            } else {
                query.where(payment.nationality.ne(fileSelectedDTO.getNationality().getValue()));
            }
        }

        if (!CollectionUtils.isEmpty(fileSelectedDTO.getLastStatusNotIn())) {
            query.where(payment.lastStatus.notIn(fileSelectedDTO.getLastStatusNotIn()));
        }

        return query
                .setHint(HibernateHints.HINT_FETCH_SIZE, 10000)
                .setHint(HibernateHints.HINT_READ_ONLY, true)
                .stream();
    }

    @Transactional(propagation = Propagation.MANDATORY)
    @Override
    public Stream<PaymentQueryBankFileDTO> getAsStream(Integer systemId, SystemTypeEnum systemType, PaymentStatus lastStatus, QueryPaymentsConditionForCreateFileDTO condition) {
        QPaymentEntity payment = QPaymentEntity.paymentEntity;
        QPensionPaymentEntity pensionPayment =
                QPensionPaymentEntity.pensionPaymentEntity;

        Expression<String> pensionIdExpression;

        JPAQuery<?> baseQuery = queryFactory
                .from(payment)
                .orderBy(payment.id.asc());

        if (systemType == SystemTypeEnum.PENSION) {

            baseQuery.leftJoin(pensionPayment)
                    .on(pensionPayment.id.eq(payment.id));
            pensionIdExpression = pensionPayment.pensionerNumber;

        } else {
            pensionIdExpression = Expressions.nullExpression(String.class);
        }

        JPAQuery<PaymentQueryBankFileDTO> query = baseQuery.select(
                Projections.bean(
                        PaymentQueryBankFileDTO.class,
                        payment.id,
                        payment.nationalCode,
                        payment.accountNumber,
                        payment.firstName,
                        payment.lastName,
                        payment.amount,
                        payment.periodPersianMonthDate.as("periodPersianMonthDate"),
                        payment.alphabetCode,
                        payment.referencedPayment.branch.code.as("branchCode"),
                        payment.nationality.as("nationalityCode"),
                        ExpressionUtils.as(pensionIdExpression, "pensionerNumber")
                )
        );
        if (systemId == null) {
            throw new BadRequestException("system.is.required");
        }
        BooleanExpression predicate = payment.referencedPayment.system.id.eq(systemId)
                .and(payment.lastStatus.eq(lastStatus));

        if (condition.getIsCoworker() != null) {
            predicate = predicate.and(pensionPayment.coworker.eq(condition.getIsCoworker()));
        }
        if (condition.getBankId() != null) {
            predicate = predicate.and(payment.referencedPayment.bank.id.eq(condition.getBankId()));
        }
        if (condition.getInsuranceNumber() != null) {
            predicate = predicate.and(payment.insuranceNumber.eq(condition.getInsuranceNumber()));
        }
        if (condition.getPensionerNumber() != null) {
            predicate = predicate.and(pensionPayment.pensionerNumber.eq(condition.getPensionerNumber()));
        }
        if (condition.getAccountNumber() != null) {
            predicate = predicate.and(payment.accountNumber.eq(condition.getAccountNumber()));
        }
        if (condition.getNationalCode() != null) {
            predicate = predicate.and(payment.nationalCode.eq(condition.getNationalCode()));
        }
        if (condition.getEffectivePersianDate() != null) {
            predicate = predicate.and(payment.effectivePersianDate.eq(condition.getEffectivePersianDate()));
        }
        if (condition.getNationalityCode() != null) {
            predicate = predicate.and(payment.nationality.eq(condition.getNationalityCode()));
        }
        if (condition.getSubSystemId() != null) {
            predicate = predicate.and(payment.referencedPayment.subSystem.id.eq(condition.getSubSystemId()));
        }
        if (condition.getPeriodPersianMonthDate() != null) {
            predicate = predicate.and(payment.periodPersianMonthDate.eq(condition.getPeriodPersianMonthDate()));
        }

        return query.where(predicate)
                .setHint(HibernateHints.HINT_FETCH_SIZE, 10000)
                .setHint(HibernateHints.HINT_READ_ONLY, true)
                .stream();
    }
}
