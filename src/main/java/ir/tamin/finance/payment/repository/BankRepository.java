package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.entity.BankEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BankRepository extends JpaRepository<BankEntity, Integer>, JpaSpecificationExecutor<BankEntity>, QuerydslPredicateExecutor<BankEntity> {
    Optional<BankEntity> findByCode(String bankCode);

    Page<BankEntity> findAll(Specification<BankEntity> spec, Pageable pageable);
}
