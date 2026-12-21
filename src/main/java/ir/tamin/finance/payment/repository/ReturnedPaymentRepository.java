package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.entity.ReturnedPaymentEntity;
import ir.tamin.finance.payment.enums.PublishStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface ReturnedPaymentRepository extends JpaRepository<ReturnedPaymentEntity, Long> {
    List<ReturnedPaymentEntity> findByPublishStatus(PublishStatus publishStatus);

    @Modifying
    @Query("""
                update ReturnedPaymentEntity rp
                set rp.publishStatus = :publishStatus
                where rp.id in :ids
            """)
    void updatePublishStatusByIds(@Param("publishStatus") PublishStatus publishStatus, @Param("ids") List<Long> ids);
}
