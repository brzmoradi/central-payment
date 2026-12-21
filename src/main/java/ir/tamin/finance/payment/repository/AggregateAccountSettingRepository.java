package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.entity.AggregateAccountSettingEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface AggregateAccountSettingRepository extends JpaRepository<AggregateAccountSettingEntity, Long>,
        JpaSpecificationExecutor<AggregateAccountSettingEntity> {


    Page<AggregateAccountSettingEntity> findAllBySystemType_Id(Integer systemTypeId , Pageable pageable);

}
