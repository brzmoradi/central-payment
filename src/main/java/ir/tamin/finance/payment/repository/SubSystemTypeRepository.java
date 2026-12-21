package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.entity.SubSystemTypeEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface SubSystemTypeRepository extends JpaRepository<SubSystemTypeEntity, Integer>, JpaSpecificationExecutor<SubSystemTypeEntity> {

    Optional<SubSystemTypeEntity> findByCode(String code);

}
