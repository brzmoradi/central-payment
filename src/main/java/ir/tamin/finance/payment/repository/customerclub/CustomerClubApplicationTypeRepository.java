package ir.tamin.finance.payment.repository.customerclub;

import ir.tamin.finance.payment.entity.customerclub.CustomerClubApplicationTypeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerClubApplicationTypeRepository extends JpaRepository<CustomerClubApplicationTypeEntity, Integer> {
    Optional<CustomerClubApplicationTypeEntity> findByCode(Integer code);
}
