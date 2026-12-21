package ir.tamin.finance.payment.repository.pension;

import com.querydsl.core.Tuple;
import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.NumberExpression;
import com.querydsl.core.types.dsl.SimpleExpression;
import com.querydsl.core.types.dsl.StringExpression;
import com.querydsl.jpa.impl.JPAQueryFactory;
import com.querydsl.sql.SQLExpressions;
import ir.tamin.finance.payment.dto.rejectedpayment.PensionRejectedPaymentDTO;
import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentCalculateDTO;
import ir.tamin.finance.payment.entity.QBankEntity;
import ir.tamin.finance.payment.entity.QBranchEntity;
import ir.tamin.finance.payment.entity.QPaymentEntity;
import ir.tamin.finance.payment.entity.QPaymentGroupDetailEntity;
import ir.tamin.finance.payment.entity.QPaymentGroupEntity;
import ir.tamin.finance.payment.entity.QPensionPaymentEntity;
import ir.tamin.finance.payment.entity.QRejectedPaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.repository.RejectedPaymentNativeQueryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class PensionRejectedPaymentNativeQueryRepositoryImpl implements RejectedPaymentNativeQueryRepository<PensionRejectedPaymentDTO> {

    protected final JPAQueryFactory queryFactory;

    QRejectedPaymentEntity rejectedPayment = QRejectedPaymentEntity.rejectedPaymentEntity;
    QPensionPaymentEntity qPensionPaymentEntity = QPensionPaymentEntity.pensionPaymentEntity;
    QPaymentGroupDetailEntity paymentGroupDetail = QPaymentGroupDetailEntity.paymentGroupDetailEntity;
    QPaymentGroupEntity qPaymentGroup = QPaymentGroupEntity.paymentGroupEntity;
    QBankEntity bank = QBankEntity.bankEntity;
    QBranchEntity branch = QBranchEntity.branchEntity;

    QPaymentEntity qPayment = QPaymentEntity.paymentEntity;

    NumberExpression<Long> rejectedPaymentId = rejectedPayment.id.as("id");
    NumberExpression<Long> paymentId = qPensionPaymentEntity.id.as("paymentId");
    StringExpression branchName = branch.name.as("branchName");
    StringExpression branchCode = branch.code.as("branchCode");

    StringExpression bankCode = bank.code.as("bankCode");
    StringExpression bankTitle = bank.title.as("bankTitle");
    StringExpression nationalityCode = qPensionPaymentEntity.nationality.as("nationalityCode");
    NumberExpression<Long> paymentGroupId = rejectedPayment.paymentGroup.id.as("paymentGroupId");

    SimpleExpression<Long> totalCount = SQLExpressions.count().over().as("total_count");

    @Override
    public Page<PensionRejectedPaymentDTO> get(Integer systemTypeId, Predicate predicate, OrderSpecifier[] orderSpecifiers, Pageable pageable) {

        List<Tuple> resultTuple = queryFactory.select(
                        rejectedPaymentId,
                        paymentId,
                        qPensionPaymentEntity.insuranceNumber,
                        branchName,
                        branchCode,
                        qPensionPaymentEntity.amount,
                        qPensionPaymentEntity.accountNumber,
                        qPensionPaymentEntity.createdDate,
                        bankCode,
                        bankTitle,
                        qPensionPaymentEntity.firstName,
                        qPensionPaymentEntity.lastName,
                        qPensionPaymentEntity.nationalCode,
                        nationalityCode,
                        qPensionPaymentEntity.referenceId,
                        paymentGroupId,
                        rejectedPayment.rejectType,
                        rejectedPayment.rejectStatus,
                        qPensionPaymentEntity.lastStatus,
                        rejectedPayment.description,
                        rejectedPayment.rejectReasonType,
                        qPensionPaymentEntity.pensionerNumber,
                        totalCount
                )
                .from(rejectedPayment)
                .join(qPensionPaymentEntity).on(rejectedPayment.payment.id.eq(qPensionPaymentEntity.id))
                .leftJoin(paymentGroupDetail)
                .on(paymentGroupDetail.payment.id.eq(qPensionPaymentEntity.id))
                .leftJoin(bank).on(qPensionPaymentEntity.referencedPayment.bank.id.eq(bank.id))
                .leftJoin(branch).on(qPensionPaymentEntity.referencedPayment.branch.id.eq(branch.id))
                .where(predicate)
                .where(qPensionPaymentEntity.referencedPayment.system.id.eq(systemTypeId))
                .orderBy(orderSpecifiers)
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .fetch();

        return new PageImpl<>(
                resultTuple.stream().map(this::fromTuple).collect(Collectors.toList()),
                pageable,
                resultTuple.stream().findFirst().map(t -> t.get(totalCount)).orElse(0L)
        );
    }

    private PensionRejectedPaymentDTO fromTuple(Tuple tuple) {
        PensionRejectedPaymentDTO result = new PensionRejectedPaymentDTO();
        result.setId(tuple.get(rejectedPaymentId));
        result.setPaymentId(tuple.get(paymentId));
        result.setInsuranceNumber(tuple.get(qPensionPaymentEntity.insuranceNumber));
        result.setBranchName(tuple.get(branchName));
        result.setBranchCode(tuple.get(branchCode));
        result.setAmount(tuple.get(qPensionPaymentEntity.amount));
        result.setAccountNumber(tuple.get(qPensionPaymentEntity.accountNumber));
        result.setCreatedDate(tuple.get(qPensionPaymentEntity.createdDate));
        result.setBankCode(tuple.get(bankCode));
        result.setRejectStatus(tuple.get(rejectedPayment.rejectStatus));
        result.setPaymentGroupStatus(tuple.get(qPaymentGroup.lastStatus));
        result.setNationality(tuple.get(nationalityCode));
        result.setBankTitle(tuple.get(bankTitle));
        result.setFirstName(tuple.get(qPensionPaymentEntity.firstName));
        result.setLastName(tuple.get(qPensionPaymentEntity.lastName));
        result.setNationalCode(tuple.get(qPensionPaymentEntity.nationalCode));
        result.setReferenceId(tuple.get(qPensionPaymentEntity.referenceId));
        result.setPaymentGroupId(tuple.get(paymentGroupId));
        result.setRejectType(tuple.get(rejectedPayment.rejectType));
        result.setRejectReasonType(tuple.get(rejectedPayment.rejectReasonType));
        result.setDescription(tuple.get(rejectedPayment.description));
        result.setPensionerNumber(tuple.get(qPensionPaymentEntity.pensionerNumber));
        return result;
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }


    @Override
    public RejectedPaymentCalculateDTO calculate(Integer systemTypeId, Predicate predicate) {

        return queryFactory
                .select(Projections.constructor(
                        RejectedPaymentCalculateDTO.class,
                        rejectedPayment.count().coalesce(0L),
                        qPayment.amount.sum().coalesce(0L)))
                .from(rejectedPayment)
                .join(rejectedPayment.payment, qPayment)
                .where(predicate)
                .where(qPayment.referencedPayment.system.id.eq(systemTypeId))
                .fetchOne();
    }

    @Override
    public RejectedPaymentCalculateDTO calculateByGroupId(Integer systemTypeId, Long paymentGroupId, Predicate predicate) {

        queryFactory
                .select(Projections.constructor(
                        RejectedPaymentCalculateDTO.class,
                        rejectedPayment.count(),
                        qPayment.amount.sum().coalesce(0L)))
                .from(rejectedPayment)
                .join(rejectedPayment.payment, qPayment)
                .where(predicate,
                        rejectedPayment.systemType.id.eq(systemTypeId),
                        rejectedPayment.paymentGroup.id.eq(paymentGroupId)
                )
                .fetch();

        return null;
    }
}
