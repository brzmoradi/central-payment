package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.entity.AlphabetEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;

public interface AlphabetRepository extends JpaRepository<AlphabetEntity, Integer>, JpaSpecificationExecutor<AlphabetEntity> {
    Optional<AlphabetEntity> findByAlphabetLetter(String letter);
    Optional<AlphabetEntity> findFirstByAlphabetCode(Integer code);
    Page<AlphabetEntity> findAll(Specification<AlphabetEntity> spec, Pageable pageable);
    List<AlphabetEntity> findAllByAlphabetCodeIn(List<Integer> codes);
}
