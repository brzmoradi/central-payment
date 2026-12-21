package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.entity.ProvinceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProvinceRepository extends JpaRepository<ProvinceEntity, Integer> {
    Optional<ProvinceEntity> findByCode(String code);
}
