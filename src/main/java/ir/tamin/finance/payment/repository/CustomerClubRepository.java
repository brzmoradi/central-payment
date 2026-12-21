package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.entity.CustomerClubPaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerClubRepository extends JpaRepository<CustomerClubPaymentEntity, Long> {
}
