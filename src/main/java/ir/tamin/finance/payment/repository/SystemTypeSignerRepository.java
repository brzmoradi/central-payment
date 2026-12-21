package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.entity.SystemTypeSignerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SystemTypeSignerRepository extends JpaRepository<SystemTypeSignerEntity, Integer> {

    Optional<SystemTypeSignerEntity> findBySystemType_Id(Integer systemTypeId);
}
