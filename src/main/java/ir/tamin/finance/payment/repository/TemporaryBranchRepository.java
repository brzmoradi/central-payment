package ir.tamin.finance.payment.repository;

import com.querydsl.core.types.dsl.BooleanExpression;
import ir.tamin.finance.payment.entity.QPaymentEntity;

import java.util.List;

public interface TemporaryBranchRepository {
    void initiate(List<Integer> branchIds);

    long count();

    List<Integer> getAll();

    boolean existsAnyBranch();

    BooleanExpression selectedBranches(QPaymentEntity qPaymentEntity);
}
