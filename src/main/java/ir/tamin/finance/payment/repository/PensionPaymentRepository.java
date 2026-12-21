package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.entity.PensionPaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PensionPaymentRepository extends JpaRepository<PensionPaymentEntity, Long> {
}
