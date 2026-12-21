package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.dto.returning.ReturnPaymentDetailWithNotHeadProjection;
import ir.tamin.finance.payment.entity.ReturnPaymentDetailEntity;
import ir.tamin.finance.payment.enums.PublishStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Stream;

@Repository
public interface ReturnPaymentDetailRepository extends JpaRepository<ReturnPaymentDetailEntity, Long> {

    @Query("""
                SELECT d
                FROM ReturnPaymentDetailEntity d
                WHERE d.returnPaymentHead.id = :headId
                  AND d.publishStatus = :status
                ORDER BY d.id
            """)
    Stream<ReturnPaymentDetailEntity> streamPendingDetails(
            @Param("headId") Long headId,
            @Param("status") PublishStatus status
    );

    long countByReturnPaymentHeadIdAndPublishStatus(
            Long headId,
            PublishStatus status
    );

    @Modifying
    @Query("""
                UPDATE ReturnPaymentDetailEntity d
                SET d.publishStatus = :status,
                    d.processingStartedAt = :processingStartedAt
                WHERE d.id IN :ids
                  AND d.publishStatus = :expectedStatus
            """)
    int markProcessing(
            @Param("ids") List<Long> ids,
            @Param("expectedStatus") PublishStatus expectedStatus,
            @Param("status") PublishStatus status,
            @Param("processingStartedAt")
            LocalDateTime processingStartedAt
    );

    @Modifying
    @Query("""
                UPDATE ReturnPaymentDetailEntity d
                SET d.publishStatus = :status,
                    d.sentTime = :sentTime,
                    d.processingStartedAt = null,
                    d.lastError = null
                WHERE d.id IN :ids
            """)
    int markSent(
            @Param("ids") List<Long> ids,
            @Param("status") PublishStatus status,
            @Param("sentTime") LocalDateTime sentTime
    );

    @Modifying
    @Query("""
                UPDATE ReturnPaymentDetailEntity d
                SET d.publishStatus = :status,
                    d.retryCount = COALESCE(d.retryCount, 0) + 1,
                    d.lastError = :error,
                    d.processingStartedAt = null
                WHERE d.id = :id
            """)
    int markFailed(
            @Param("id") Long id,
            @Param("status") PublishStatus status,
            @Param("error") String error
    );


    @Query(value = """
            SELECT
                MIN(pd.id) AS minId,
                MAX(pd.id) AS maxId,
                COUNT(*) AS totalCount
            FROM (
                SELECT rpd.id
                FROM tb_return_payment_detail rpd
                WHERE rpd.system_type_id = :systemTypeId
                  AND rpd.return_payment_head_id IS NULL
                ORDER BY rpd.id
                FETCH FIRST :rowCount ROWS ONLY
            ) pd
            """, nativeQuery = true)
    ReturnPaymentDetailWithNotHeadProjection calculatingReturnPaymentDetailWithNoHead(
            @Param("systemTypeId") Integer systemTypeId,
            @Param("rowCount") Integer rowCount
    );

    @Modifying
    @Query(value = """
            UPDATE tb_return_payment_detail rpd
            SET
                rpd.return_payment_head_id = :headId,
                rpd.publish_status = :publishStatus,
                rpd.payload = (
                    SELECT JSON_OBJECT(
                      key 'referenceId' VALUE p.reference_id, 
                      key 'paymentId' VALUE p.id
                    )
                    FROM tb_payment p
                    WHERE p.id = rpd.payment_id
                )
            WHERE rpd.system_type_id = :systemTypeId
              AND rpd.return_payment_head_id IS NULL
              AND rpd.id BETWEEN :minId AND :maxId
            """, nativeQuery = true)
    int updatePayloadAndHeadForReceivedPayments(
            @Param("headId") Long headId,
            @Param("publishStatus") Integer publishStatus,
            @Param("systemTypeId") Integer systemTypeId,
            @Param("minId") Long minId,
            @Param("maxId") Long maxId
    );
}
