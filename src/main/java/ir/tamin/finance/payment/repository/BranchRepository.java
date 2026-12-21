package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.entity.BranchEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BranchRepository extends JpaRepository<BranchEntity, Integer>, JpaSpecificationExecutor<BranchEntity> {
    Optional<BranchEntity> findByCode(String branchCode);
}
