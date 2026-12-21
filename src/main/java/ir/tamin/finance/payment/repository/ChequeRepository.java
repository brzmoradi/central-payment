package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.entity.ChequeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChequeRepository extends JpaRepository<ChequeEntity, Long> {
}
