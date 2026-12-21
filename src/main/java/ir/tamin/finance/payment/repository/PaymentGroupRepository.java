package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.entity.PaymentGroupEntity;
import ir.tamin.finance.payment.enums.PaymentGroupStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Repository
public interface PaymentGroupRepository extends JpaRepository<PaymentGroupEntity, Long>,
        JpaSpecificationExecutor<PaymentGroupEntity>,
        QuerydslPredicateExecutor<PaymentGroupEntity> {

    @Modifying
    @Query("UPDATE PaymentGroupEntity p SET p.lastStatus = :status WHERE p.id = :id")
    void updateLastStatusById(@Param("status") PaymentGroupStatus paymentGroupStatus,
                              @Param("id") Long paymentGroupId);


    @Modifying
    @Transactional(propagation = Propagation.MANDATORY)
    @Query(value = """
            UPDATE TB_PAYMENT_GROUP
            SET last_status = :lastStatus,
                updated_by = :updatedBy,
                updated_date = :updatedDate
            WHERE id = :id
            """, nativeQuery = true)
    long updateLastStatusById(
            @Param("id") Long id,
            @Param("lastStatus") String lastStatus,
            @Param("updatedBy") String updatedBy,
            @Param("updatedDate") LocalDateTime updatedDate
    );

}
