package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.entity.SystemTypePaymentModeEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SystemTypePaymentModeRepository extends JpaRepository<SystemTypePaymentModeEntity, Integer>,
        JpaSpecificationExecutor<SystemTypePaymentModeEntity>,
        QuerydslPredicateExecutor<SystemTypePaymentModeEntity> {

    List<SystemTypePaymentModeEntity> findBySystemType_systemTypeAndIsActiveIsTrue(SystemTypeEnum systemType);

}
