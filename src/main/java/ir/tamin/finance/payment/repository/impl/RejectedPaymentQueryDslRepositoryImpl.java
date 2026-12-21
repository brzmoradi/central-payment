package ir.tamin.finance.payment.repository.impl;

import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentCountRejectTypeDTO;
import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentQueryWithPaymentGroupDTO;
import ir.tamin.finance.payment.entity.QRejectedPaymentEntity;
import ir.tamin.finance.payment.enums.RejectType;
import ir.tamin.finance.payment.enums.RejectionStatus;
import ir.tamin.finance.payment.enums.ReturnStage;
import ir.tamin.finance.payment.repository.RejectedPaymentQueryDslRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;


@Repository
@RequiredArgsConstructor
public class RejectedPaymentQueryDslRepositoryImpl implements RejectedPaymentQueryDslRepository {

    private final JPAQueryFactory jpaQueryFactory;

    @Override
    public List<RejectedPaymentQueryWithPaymentGroupDTO> getWithPaymentGroup(Long paymentGroupId, Integer systemTypeId, RejectType rejectType, RejectionStatus rejectionStatus) {
        var qRejectedPaymentEntity = QRejectedPaymentEntity.rejectedPaymentEntity;
        return jpaQueryFactory
                .select(Projections.bean(RejectedPaymentQueryWithPaymentGroupDTO.class,
                        qRejectedPaymentEntity.id.as("rejectedPaymentId"),
                        qRejectedPaymentEntity.payment.id.as("paymentId")))
                .from(qRejectedPaymentEntity)
                .where(getPredicate(paymentGroupId, systemTypeId, rejectType, rejectionStatus))
                .fetch();
    }

    @Override
    public JPAQuery<Long> getSelectedPaymentIds(BooleanExpression predicate) {
        var qRejectedPaymentEntity = QRejectedPaymentEntity.rejectedPaymentEntity;
        return jpaQueryFactory
                .select(qRejectedPaymentEntity.payment.id)
                .from(qRejectedPaymentEntity)
                .where(predicate);
    }

    @Override
    public JPAQuery<Long> getSelectedIds(BooleanExpression predicate) {
        var qRejectedPaymentEntity = QRejectedPaymentEntity.rejectedPaymentEntity;
        return jpaQueryFactory
                .select(qRejectedPaymentEntity.id)
                .from(qRejectedPaymentEntity)
                .where(predicate);
    }

    public JPAQuery<Long> getSelectedPaymentIds(Long paymentGroupId, Integer systemTypeId, RejectType rejectType, RejectionStatus rejectionStatus) {
        var qRejectedPaymentEntity = QRejectedPaymentEntity.rejectedPaymentEntity;
        return jpaQueryFactory
                .select(qRejectedPaymentEntity.payment.id)
                .from(qRejectedPaymentEntity)
                .where(getPredicate(paymentGroupId, systemTypeId, rejectType, rejectionStatus));
    }


    @Override
    public JPAQuery<Long> getSelectedIds(Long paymentGroupId, Integer systemTypeId, RejectType rejectType, RejectionStatus rejectionStatus) {
        var qRejectedPaymentEntity = QRejectedPaymentEntity.rejectedPaymentEntity;
        return jpaQueryFactory
                .select(qRejectedPaymentEntity.id)
                .from(qRejectedPaymentEntity)
                .where(getPredicate(paymentGroupId, systemTypeId, rejectType, rejectionStatus));
    }

    @Override
    public long updateRejectionStatus(JPAQuery<Long> selectedIds, RejectionStatus rejectStatus) {
        var qRejectedPaymentEntity = QRejectedPaymentEntity.rejectedPaymentEntity;
        return jpaQueryFactory.update(qRejectedPaymentEntity)
                .set(qRejectedPaymentEntity.rejectStatus, rejectStatus)
                .where(qRejectedPaymentEntity.id.in(selectedIds))
                .execute();
    }


    public long updateSelectedRejectedPaymentIds(JPAQuery<Long> selectedIds, RejectionStatus rejectStatus) {
        var qRejectedPaymentEntity = QRejectedPaymentEntity.rejectedPaymentEntity;
        return jpaQueryFactory.update(qRejectedPaymentEntity)
                .set(qRejectedPaymentEntity.rejectStatus, rejectStatus)
                .where(qRejectedPaymentEntity.id.in(selectedIds))
                .execute();
    }

    @Override
    public List<RejectedPaymentQueryWithPaymentGroupDTO> getWithPaymentGroupIdAndRejectedPaymentId(Long paymentGroupId, List<Long> rejectedPaymentIds, Integer systemTypeId, RejectType rejectType, RejectionStatus rejectionStatus) {
        var qRejectedPaymentEntity = QRejectedPaymentEntity.rejectedPaymentEntity;
        return jpaQueryFactory
                .select(Projections.bean(RejectedPaymentQueryWithPaymentGroupDTO.class,
                        qRejectedPaymentEntity.id.as("rejectedPaymentId"),
                        qRejectedPaymentEntity.payment.id.as("paymentId")))
                .from(qRejectedPaymentEntity)
                .where(qRejectedPaymentEntity.id.in(rejectedPaymentIds))
                .where(getPredicate(paymentGroupId, systemTypeId, rejectType, rejectionStatus))
                .fetch();
    }

    @Override
    public List<RejectedPaymentCountRejectTypeDTO> getRejectTypesCountWithPaymentGroup(Long paymentGroupId, Integer systemTypeId, RejectionStatus rejectionStatus) {
        var qRejectedPaymentEntity = QRejectedPaymentEntity.rejectedPaymentEntity;
        return jpaQueryFactory.select(Projections.bean(RejectedPaymentCountRejectTypeDTO.class,
                        qRejectedPaymentEntity.count().as("count"),
                        qRejectedPaymentEntity.rejectType))
                .from(qRejectedPaymentEntity)
                .groupBy(qRejectedPaymentEntity.rejectType)
                .where(qRejectedPaymentEntity.paymentGroup.id.eq(paymentGroupId)
                        .and(qRejectedPaymentEntity.systemType.id.eq(systemTypeId))
                        .and(qRejectedPaymentEntity.rejectStatus.eq(rejectionStatus)))
                .fetch();
    }

    @Override
    public RejectedPaymentCountRejectTypeDTO getCountWithPaymentGroup(Long paymentGroupId, Integer systemTypeId, RejectType rejectType, RejectionStatus rejectionStatus) {
        var qRejectedPaymentEntity = QRejectedPaymentEntity.rejectedPaymentEntity;
        return jpaQueryFactory.select(Projections.bean(RejectedPaymentCountRejectTypeDTO.class,
                        qRejectedPaymentEntity.count().as("count"),
                        qRejectedPaymentEntity.rejectType))
                .from(qRejectedPaymentEntity)
                .groupBy(qRejectedPaymentEntity.rejectType)
                .where(getPredicate(paymentGroupId, systemTypeId, rejectType, rejectionStatus))
                .fetchOne();
    }

    @Override
    public RejectedPaymentCountRejectTypeDTO getCountWithPaymentGroup(BooleanExpression predicate) {
        var qRejectedPaymentEntity = QRejectedPaymentEntity.rejectedPaymentEntity;
        return jpaQueryFactory.select(Projections.bean(RejectedPaymentCountRejectTypeDTO.class,
                        qRejectedPaymentEntity.count().as("count"),
                        qRejectedPaymentEntity.rejectType))
                .from(qRejectedPaymentEntity)
                .groupBy(qRejectedPaymentEntity.rejectType)
                .where(predicate)
                .fetchOne();
    }

    @Override
    public long setStatus(JPAQuery<Long> selectedIds, RejectionStatus rejectionStatus , String decidedBy , ReturnStage returnStage) {
        var qRejectedPaymentEntity = QRejectedPaymentEntity.rejectedPaymentEntity;
        return jpaQueryFactory.update(qRejectedPaymentEntity)
                .set(qRejectedPaymentEntity.rejectStatus, rejectionStatus)
                .set(qRejectedPaymentEntity.decidedBy, decidedBy)
                .set(qRejectedPaymentEntity.returnStage, returnStage)
                .set(qRejectedPaymentEntity.decidedDate, LocalDateTime.now())
                .where(qRejectedPaymentEntity.id.in(selectedIds))
                .execute();
    }

    @Override
    public BooleanExpression getPredicate(Long paymentGroupId, Integer systemTypeId, RejectType rejectType, RejectionStatus rejectionStatus) {
        var qRejectedPaymentEntity = QRejectedPaymentEntity.rejectedPaymentEntity;
        return qRejectedPaymentEntity.paymentGroup.id.eq(paymentGroupId)
                .and(qRejectedPaymentEntity.rejectStatus.eq(rejectionStatus)
                        .and(qRejectedPaymentEntity.systemType.id.eq(systemTypeId)
                                .and(qRejectedPaymentEntity.rejectType.eq(rejectType))));
    }

    @Override
    public long getCount(JPAQuery<Long> query) {
        return query.fetchCount();
    }
}
