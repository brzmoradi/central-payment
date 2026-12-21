package ir.tamin.finance.payment.repository.payment.report.branchespayments;

import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.jpa.impl.JPAQueryFactory;
import com.querydsl.sql.SQLExpressions;
import ir.tamin.finance.payment.dto.payment.PaymentBranchResult;
import ir.tamin.finance.payment.dto.payment.PaymentPdfReportResult;
import ir.tamin.finance.payment.dto.payment.TempPaymentBranchResult;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.entity.QBranchEntity;
import ir.tamin.finance.payment.entity.QProvinceEntity;
import ir.tamin.finance.payment.repository.payment.PaymentTableResolverProcessor;
import ir.tamin.finance.payment.repository.payment.report.BaseReportRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.beans.Introspector;
import java.util.List;
import java.util.stream.Collectors;

@Repository
@AllArgsConstructor
public abstract class BranchesPaymentsRepository<E extends PaymentEntity> implements BaseReportRepository {

    protected final JPAQueryFactory queryFactory;
    private final PaymentTableResolverProcessor<E> resolverProcessor;

    public String getPathBuilderVariable() {
        return Introspector.decapitalize(PaymentEntity.class.getSimpleName());
    }

    public Page<PaymentBranchResult> searchBranchesPayments(Predicate predicate, OrderSpecifier<?>[] orderSpecifiers, Pageable pageable) {
        var paymentTable = resolverProcessor.getPaymentTableResolver(getSystemType());
        var branch = QBranchEntity.branchEntity;
        var province = QProvinceEntity.provinceEntity;

        List<TempPaymentBranchResult> tempResult = queryFactory.select(Projections.constructor(TempPaymentBranchResult.class,
                        branch.code,
                        branch.name,
                        paymentTable.table().count().coalesce(0L),
                        paymentTable.amount().sum().coalesce(0L),
                        SQLExpressions.count().over().as("total_count")
                ))
                .from(branch)
                .join(province).on(province.id.eq(branch.province.id))
                .leftJoin(paymentTable.table()).on(branch.id.eq(paymentTable.branch().id))
                .where(predicate)
                .groupBy(branch.code, branch.name)
                .orderBy(orderSpecifiers)
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .fetch();

        return new PageImpl<>(
                toPaymentBranchResultList(tempResult),
                pageable,
                tempResult.isEmpty() ? 0 : tempResult.getFirst().totalCount()
        );
    }

    public List<PaymentPdfReportResult> searchBranchesPayments(Predicate predicate, OrderSpecifier<?>[] orderSpecifiers) {
        var paymentTable = resolverProcessor.getPaymentTableResolver(getSystemType());
        var branch = QBranchEntity.branchEntity;
        var province = QProvinceEntity.provinceEntity;

        return queryFactory.select(Projections.constructor(PaymentPdfReportResult.class,
                        branch.code,
                        branch.name,
                        paymentTable.table().count().coalesce(0L),
                        paymentTable.amount().sum().coalesce(0L)
                ))
                .from(branch)
                .join(province).on(province.id.eq(branch.province.id))
                .leftJoin(paymentTable.table()).on(branch.id.eq(paymentTable.branch().id))
                .where(predicate)
                .groupBy(branch.code, branch.name)
                .orderBy(orderSpecifiers)
                .fetch();
    }

    private static List<PaymentBranchResult> toPaymentBranchResultList(List<TempPaymentBranchResult> tempResult) {
        return tempResult.stream()
                .map(TempPaymentBranchResult::toPaymentProvinceResult)
                .collect(Collectors.toList());
    }
}
