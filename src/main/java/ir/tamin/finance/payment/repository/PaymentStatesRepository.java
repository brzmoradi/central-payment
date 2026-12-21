package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.entity.PaymentStatesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentStatesRepository extends JpaRepository<PaymentStatesEntity, Long> {
    List<PaymentStatesEntity> findAllByPayment_idOrderByCreatedDate(Long paymentId);
}
