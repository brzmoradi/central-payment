package ir.tamin.finance.payment.repository.impl;

import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQueryFactory;
import ir.tamin.finance.payment.dto.branch.TempProvinceBranchResult;
import ir.tamin.finance.payment.entity.QBranchEntity;
import ir.tamin.finance.payment.entity.QProvinceEntity;
import ir.tamin.finance.payment.repository.BranchNativeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@RequiredArgsConstructor
@Repository
public class BranchNativeRepositoryImpl implements BranchNativeRepository {
    private final JPAQueryFactory jpaQueryFactory;

    @Override
    public List<TempProvinceBranchResult> findProvincialBranches(Predicate predicate, OrderSpecifier<?>[] orderSpecifiers) {
        var branch = QBranchEntity.branchEntity;
        var province = QProvinceEntity.provinceEntity;

        var tupleList = jpaQueryFactory
                .select(branch.id, branch.name, branch.code, branch.management.code, province.id, province.code, province.name)
                .from(branch)
                .join(province)
                .on(branch.province.id.eq(province.id))
                .where(predicate)
                .fetch();

        return tupleList.stream()
                .map(tuple -> new TempProvinceBranchResult(
                                tuple.get(branch.id),
                                tuple.get(branch.name),
                                tuple.get(branch.code),
                                tuple.get(branch.management.code),
                                tuple.get(province.id),
                                tuple.get(province.code),
                                tuple.get(province.name)
                        )
                ).toList();

    }
}
