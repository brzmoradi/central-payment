package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.entity.ReturnPaymentHeadEntity;
import ir.tamin.finance.payment.enums.ReturnStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface ReturnPaymentHeadRepository extends JpaRepository<ReturnPaymentHeadEntity, Long> {

    @Query(value = """
            SELECT *
            FROM TB_RETURN_PAYMENT_HEAD
            WHERE ROWID = (
                SELECT ROWID
                FROM (
                    SELECT ROWID
                    FROM TB_RETURN_PAYMENT_HEAD
                    WHERE return_status = :returnStatus
                    ORDER BY created_date ASC
                )
                WHERE ROWNUM = 1
            )
            FOR UPDATE SKIP LOCKED
            """,
            nativeQuery = true)
    ReturnPaymentHeadEntity findHeadForUpdate(String returnStatus);

    @Modifying
    @Query("""
                UPDATE ReturnPaymentHeadEntity h
                SET h.returnStatus = :status,
                    h.processingStartedAt = :processingStartedAt,
                    h.processingEndedAt = :processingEndedAt
                WHERE h.id = :headId
            """)
    int updateStatus(
            @Param("headId") Long headId,
            @Param("status") ReturnStatus status,
            @Param("processingStartedAt") LocalDateTime processingStartedAt,
            @Param("processingEndedAt") LocalDateTime processingEndedAt
    );


}
