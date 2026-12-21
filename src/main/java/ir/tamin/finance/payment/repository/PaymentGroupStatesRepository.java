package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.entity.PaymentGroupStatesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentGroupStatesRepository extends JpaRepository<PaymentGroupStatesEntity, Long> {

    List<PaymentGroupStatesEntity> findAllByPaymentGroupIdOrderById(Long paymentGroupId);

}
