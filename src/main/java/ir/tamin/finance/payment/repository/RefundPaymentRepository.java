package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.entity.RefundPaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RefundPaymentRepository extends JpaRepository<RefundPaymentEntity, Long> {
}
