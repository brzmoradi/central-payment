package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.entity.RejectedPaymentEntity;
import ir.tamin.finance.payment.enums.RejectType;
import ir.tamin.finance.payment.enums.RejectionStatus;
import ir.tamin.finance.payment.enums.ReturnStage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface RejectedPaymentRepository extends JpaRepository<RejectedPaymentEntity, Long>,
        JpaSpecificationExecutor<RejectedPaymentEntity> {

    boolean existsByPayment_IdAndPaymentGroup_IdAndRejectTypeAndRejectStatus(Long paymentId, Long paymentGroupId, RejectType rejectType, RejectionStatus rejectStatus);

    long countByIdInAndSystemType_IdAndRejectStatusAndPaymentGroup_IdIsNull(
            List<Long> ids,
            Integer systemTypeId,
            RejectionStatus rejectStatus
    );


    long countByIdInAndSystemType_IdAndRejectStatusAndPaymentGroup_Id(
            List<Long> ids,
            Integer systemTypeId,
            RejectionStatus rejectStatus,
            Long paymentGroupId
    );


    @Modifying
    @Transactional(propagation = Propagation.MANDATORY)
    @Query("UPDATE RejectedPaymentEntity rp SET rp.rejectStatus = :status, rp.decidedBy = :decidedBy, rp.decidedDate = :decidedDate , rp.returnStage= :returnStage WHERE rp.id IN :ids")
    int updateRejectStatusByIds(
            @Param("ids") List<Long> ids,
            @Param("status") RejectionStatus status,
            @Param("returnStage") ReturnStage returnStage,
            @Param("decidedBy") String decidedBy,
            @Param("decidedDate") LocalDateTime decidedDate
    );

    @Modifying
    @Transactional(propagation = Propagation.MANDATORY)
    @Query("UPDATE RejectedPaymentEntity rp SET rp.rejectStatus = :status, rp.decidedBy = :decidedBy, rp.decidedDate = :decidedDate , rp.returnStage= :returnStage WHERE rp.id IN :ids and rp.paymentGroup.id = :paymentGroupId")
    int updateRejectStatusByIdsAndGroup(
            @Param("ids") List<Long> ids,
            @Param("paymentGroupId") Long paymentGroupId,
            @Param("status") RejectionStatus status,
            @Param("decidedBy") String decidedBy,
            @Param("returnStage") ReturnStage returnStage,
            @Param("decidedDate") LocalDateTime decidedDate
    );


    List<Long> findPayment_idsByPaymentGroup_IdAndRejectType(Long paymentGroupId, RejectType rejectType);


    boolean existsByPaymentGroup_IdAndRejectStatus(Long paymentGroupId, RejectionStatus rejectStatus);


    boolean existsByPayment_idInAndRejectStatus(List<Long> paymentIds, RejectionStatus rejectStatus);

}
