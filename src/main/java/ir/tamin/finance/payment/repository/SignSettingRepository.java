package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.entity.SignSettingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SignSettingRepository extends JpaRepository<SignSettingEntity, Integer> {
    Integer countBySystemTypeId(Integer systemTypeId);
    List<SignSettingEntity> findBySystemTypeId(Integer systemTypeId);
    boolean existsBySignNumberAndSystemType_Id(Short signNumber, Integer systemTypeId);

}
