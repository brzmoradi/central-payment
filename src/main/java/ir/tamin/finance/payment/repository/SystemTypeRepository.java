package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.entity.SystemTypeEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SystemTypeRepository extends JpaRepository<SystemTypeEntity, Integer>, JpaSpecificationExecutor<SystemTypeEntity> {
    Optional<SystemTypeEntity> findByCode(String code);

    Optional<SystemTypeEntity> findBySystemType(SystemTypeEnum systemType);
}
