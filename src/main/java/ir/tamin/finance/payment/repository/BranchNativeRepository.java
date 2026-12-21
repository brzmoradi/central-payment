package ir.tamin.finance.payment.repository;

import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Predicate;
import ir.tamin.finance.payment.dto.branch.TempProvinceBranchResult;

import java.util.List;

public interface BranchNativeRepository {
    List<TempProvinceBranchResult> findProvincialBranches(Predicate predicate, OrderSpecifier<?>[] orderSpecifiers);
}
