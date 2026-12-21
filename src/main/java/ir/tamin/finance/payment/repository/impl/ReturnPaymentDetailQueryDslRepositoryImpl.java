package ir.tamin.finance.payment.repository.impl;

import com.querydsl.core.types.Projections;
import com.querydsl.jpa.impl.JPAQueryFactory;
import ir.tamin.finance.payment.dto.outbox.OutBoxReturnPaymentMessageDTO;
import ir.tamin.finance.payment.dto.returnedpayment.ReturnPaymentDetailStatusDTO;
import ir.tamin.finance.payment.entity.QReturnPaymentDetailEntity;
import ir.tamin.finance.payment.enums.PublishStatus;
import ir.tamin.finance.payment.enums.RejectType;
import ir.tamin.finance.payment.enums.RejectionStatus;
import ir.tamin.finance.payment.repository.ReturnPaymentDetailQueryDslRepository;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Stream;

@Repository
@RequiredArgsConstructor
public class ReturnPaymentDetailQueryDslRepositoryImpl implements ReturnPaymentDetailQueryDslRepository {

    private final JPAQueryFactory queryFactory;

    private final EntityManager entityManager;

    @Override
    public int insertReturnPaymentDetailRejected(List<Long> rejectedPaymentIds, RejectionStatus rejectStatus, Long returnPaymentHeadId, Integer systemTypeId) {


        String sql = """
                 insert into TB_RETURN_PAYMENT_DETAIL
                           (payment_id,
                            return_payment_head_id,
                            system_type_id,
                            publish_status,
                            created_date,
                            payload)
                       select
                           p.id,
                           :returnPaymentHeadId,
                           :systemTypeId,
                           :publishStatus,
                           current_timestamp,
                           json_object(
                               key 'paymentId' value p.id,
                               key 'amount' value p.amount,
                               key 'referenceId' value p.reference_id,
                               key 'rejectReasonCode' value rp.reject_reason_type,
                               key 'rejectReasonTitle' value rp.reject_reason_title
                               returning clob
                           )
                       from TB_PAYMENT p
                       join TB_REJECTED_PAYMENT rp
                           on rp.payment_id = p.id
                       where rp.id in (:rejectedPaymentIds)
                 AND reject_status = :rejecStatus
                """;

        return entityManager.createNativeQuery(sql)
                .setParameter("returnPaymentHeadId", returnPaymentHeadId)
                .setParameter("systemTypeId", systemTypeId)
                .setParameter("rejecStatus", rejectStatus)
                .setParameter("publishStatus", PublishStatus.PENDING.getValue())
                .setParameter("rejectedPaymentIds", rejectedPaymentIds)
                .executeUpdate();
    }


    @Override
    @Transactional
    public int insertReturnPaymentDetailRejected(
            Long returnPaymentHeadId,
            Integer systemTypeId,
            Long paymentGroupId,
            RejectionStatus rejectStatus,
            RejectType rejectType
    ) {
        String sql = """
                insert into TB_RETURN_PAYMENT_DETAIL
                    (payment_id, return_payment_head_id, system_type_id, PUBLISH_STATUS, CREATED_DATE, PAYLOAD)
                select
                    p.ID,
                    :returnPaymentHeadId,
                    :systemTypeId,
                    :publishStatus,
                    current_timestamp,
                    json_object(
                        key 'paymentId' value p.ID,
                        key 'amount' value p.AMOUNT,
                        key 'referenceId' value p.REFERENCE_ID,
                        key 'rejectReasonCode' value rp.REJECT_REASON_TYPE,
                        key 'rejectReasonTitle' value rp.REJECT_REASON_TITLE
                        returning clob
                    )
                from TB_PAYMENT p
                join TB_REJECTED_PAYMENT rp
                    on rp.PAYMENT_ID = p.ID
                where rp.ID in (
                    select rp2.ID
                    from TB_REJECTED_PAYMENT rp2
                    where rp2.PAYMENT_GROUP_ID = :paymentGroupId
                      and rp2.REJECT_STATUS = :rejectStatus
                      and rp2.SYSTEM_TYPE_ID = :systemTypeId
                      and rp2.REJECT_TYPE = :rejectType
                )
                """;

        return entityManager.createNativeQuery(sql)
                .setParameter("returnPaymentHeadId", returnPaymentHeadId)
                .setParameter("systemTypeId", systemTypeId)
                .setParameter("paymentGroupId", paymentGroupId)
                .setParameter("rejectStatus", rejectStatus.getValue())
                .setParameter("rejectType", rejectType.getValue())
                .setParameter("publishStatus", PublishStatus.PENDING.getValue())
                .executeUpdate();
    }

    @Override
    public int insertReturnPaymentDetailRejected(Long returnPaymentHeadId,
                                                 Integer systemTypeId,
                                                 Long paymentGroupId,
                                                 List<Long> rejectedPaymentIds) {
        String sql = """
                insert into TB_RETURN_PAYMENT_DETAIL
                    (payment_id, return_payment_head_id, system_type_id, PUBLISH_STATUS, CREATED_DATE, PAYLOAD)
                select
                    p.ID,
                    :returnPaymentHeadId,
                    :systemTypeId,
                    :publishStatus,
                    current_timestamp,
                    json_object(
                        key 'paymentId' value p.ID,
                        key 'amount' value p.AMOUNT,
                        key 'referenceId' value p.REFERENCE_ID,
                        key 'rejectReasonCode' value rp.REJECT_REASON_TYPE,
                        key 'rejectReasonTitle' value rp.REJECT_REASON_TITLE
                        returning clob
                    )
                from TB_PAYMENT p
                join TB_REJECTED_PAYMENT rp
                    on rp.PAYMENT_ID = p.ID
                where rp.ID in (
                    select rp2.ID
                    from TB_REJECTED_PAYMENT rp2
                    where rp2.PAYMENT_GROUP_ID = :paymentGroupId
                      and rp2.id in (:rejectedPaymentIds)
                      and rp2.SYSTEM_TYPE_ID = :systemTypeId
                )
                """;

        return entityManager.createNativeQuery(sql)
                .setParameter("returnPaymentHeadId", returnPaymentHeadId)
                .setParameter("systemTypeId", systemTypeId)
                .setParameter("rejectedPaymentIds", rejectedPaymentIds)
                .setParameter("publishStatus", PublishStatus.PENDING.getValue())
                .executeUpdate();
    }

    @Override
    public int insertReturnPaymentDetailGlVerified(Long paymentGroupId, Long returnPaymentHeadId, Integer systemTypeId) {
        String sql = """
                insert into TB_RETURN_PAYMENT_DETAIL
                    (payment_id, return_payment_head_id, system_type_id, PUBLISH_STATUS, CREATED_DATE, PAYLOAD)
                select
                    p.ID,
                    :returnPaymentHeadId,
                    :systemTypeId,
                    :publishStatus,
                    current_timestamp,
                    json_object(
                        key 'paymentId' value p.ID,
                        key 'amount' value p.AMOUNT,
                        key 'referenceId' value p.REFERENCE_ID,
                        key 'systemCode' value s.code
                        returning clob
                    )
                from TB_PAYMENT p
                join TB_SYSTEM_TYPES s
                    on s.id = p.system_id
                join TB_PAYMENT_GROUP_DETAIL d
                 on d.payment_id = p.id
                where d.payment_group_id = :paymentGroupId
                """;

        return entityManager.createNativeQuery(sql)
                .setParameter("returnPaymentHeadId", returnPaymentHeadId)
                .setParameter("systemTypeId", systemTypeId)
                .setParameter("paymentGroupId", paymentGroupId)
                .setParameter("publishStatus", PublishStatus.PENDING.getValue())
                .executeUpdate();
    }


    @Transactional(readOnly = true)
    @Override
    public Stream<OutBoxReturnPaymentMessageDTO> streamPendingDetails(Long headId, PublishStatus status) {
        QReturnPaymentDetailEntity returnDetail =
                QReturnPaymentDetailEntity.returnPaymentDetailEntity;

        return queryFactory.select(Projections.bean(OutBoxReturnPaymentMessageDTO.class,
                        returnDetail.id.as("detailId"), returnDetail.payment.id.as("paymentId"), returnDetail.payload))
                .from(QReturnPaymentDetailEntity.returnPaymentDetailEntity)
                .where(returnDetail.returnPaymentHead.id.eq(headId)
                        .and(returnDetail.publishStatus.eq(status)))
                .orderBy(returnDetail.id.asc())
                .stream();
    }

    @Transactional(readOnly = true)
    @Override
    public List<ReturnPaymentDetailStatusDTO> getDetailStatus(Long returnPaymentHeadId) {
        var returnDetail =
                QReturnPaymentDetailEntity.returnPaymentDetailEntity;

        return queryFactory.select(Projections.bean(ReturnPaymentDetailStatusDTO.class,
                        returnDetail.publishStatus.as("status"), returnDetail.count().as("count")))
                .from(returnDetail)
                .groupBy(returnDetail.publishStatus)
                .where(returnDetail.returnPaymentHead.id.eq(returnPaymentHeadId))
                .fetch();
    }
}
