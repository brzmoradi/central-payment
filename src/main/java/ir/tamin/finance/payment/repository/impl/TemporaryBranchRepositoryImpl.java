package ir.tamin.finance.payment.repository.impl;

import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.JPAExpressions;
import com.querydsl.jpa.impl.JPAQueryFactory;
import ir.tamin.finance.payment.entity.QPaymentEntity;
import ir.tamin.finance.payment.entity.QTemporaryBranchEntity;
import ir.tamin.finance.payment.repository.TemporaryBranchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.sql.PreparedStatement;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class TemporaryBranchRepositoryImpl implements TemporaryBranchRepository {
    private final JPAQueryFactory queryFactory;

    private final JdbcTemplate jdbcTemplate;

    @Transactional(propagation = Propagation.MANDATORY)
    @Override
    public void initiate(List<Integer> branchIds) {

        if (CollectionUtils.isEmpty(branchIds)) {
            return;
        }

        jdbcTemplate.batchUpdate(
                "INSERT INTO TEMPORARY_BRANCH (BRANCH_ID) VALUES (?)",
                branchIds,
                1000,
                (PreparedStatement ps, Integer branchId) -> {
                    ps.setInt(1, branchId);
                }
        );
    }

    @Override
    public long count() {
        QTemporaryBranchEntity temporaryBranchEntity = QTemporaryBranchEntity.temporaryBranchEntity;
        return queryFactory.select(temporaryBranchEntity.count()).from(temporaryBranchEntity).stream().count();

    }

    @Override

    public List<Integer> getAll() {
        QTemporaryBranchEntity temporaryBranchEntity = QTemporaryBranchEntity.temporaryBranchEntity;
        return queryFactory
                .select(temporaryBranchEntity.branchId)
                .from(temporaryBranchEntity)
                .fetch();
    }

    @Override
    public boolean existsAnyBranch() {
        QTemporaryBranchEntity tempBranch = QTemporaryBranchEntity.temporaryBranchEntity;
        return queryFactory
                .selectOne()
                .from(tempBranch)
                .fetchFirst() != null;
    }

    @Override
    public BooleanExpression selectedBranches(QPaymentEntity qPaymentEntity) {
        QTemporaryBranchEntity tempBranch = QTemporaryBranchEntity.temporaryBranchEntity;
        return JPAExpressions
                .selectOne()
                .from(tempBranch)
                .where(tempBranch.branchId.eq(qPaymentEntity.referencedPayment.branch.id))
                .exists();
    }
}
