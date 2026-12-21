package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.entity.PaymentEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Repository
public interface PaymentRepository extends JpaRepository<PaymentEntity, Long> {

    @Modifying
    @Transactional(propagation = Propagation.MANDATORY)
    @Query(value = """
                UPDATE TB_PAYMENT p
                SET p.last_status = :status , p.updated_by =:updatedBy , p.updated_date = current_date
                WHERE EXISTS (
                    SELECT 1
                    FROM TB_PAYMENT_GROUP_DETAIL d
                    WHERE d.payment_id = p.id
                      AND d.payment_group_id = :groupId
                )
            """, nativeQuery = true)
    long updateLastStatusNative(
            @Param("status") String status,
            @Param("groupId") Long groupId,
            @Param("updatedBy") String updatedBy

    );

    @Modifying
    @Transactional(propagation = Propagation.MANDATORY)
    @Query(value = """
        UPDATE TB_PAYMENT p
        SET p.last_status = :status,
            p.updated_by = :updatedBy,
            p.updated_date = :updatedDate
        WHERE p.last_status = :lastStatus
          AND EXISTS (
                SELECT 1
                FROM TB_PAYMENT_GROUP_DETAIL d
                WHERE d.payment_id = p.id
                  AND d.payment_group_id = :groupId
          )
        """, nativeQuery = true)
    long updateLastStatusNative(
            @Param("groupId") Long groupId,
            @Param("lastStatus") String lastStatus,
            @Param("status") String status,
            @Param("updatedBy") String updatedBy,
            @Param("updatedDate") LocalDateTime updatedDate
    );

    @Query("SELECT p FROM PaymentEntity p " +
            "INNER JOIN p.groupDetail gd " +
            "WHERE gd.paymentGroup.id = :groupId")
    Page<PaymentEntity> findPaymentsByGroupId(
            @Param("groupId") Long groupId,
            Pageable pageable
    );

    PaymentEntity findByReferenceIdAndReferencedPaymentSystemCode(String referenceId,String systemTypeCode);
}
