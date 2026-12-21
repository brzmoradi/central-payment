package ir.tamin.finance.payment.repository.payment.report.provincespayments;

import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.jpa.JPAExpressions;
import com.querydsl.jpa.impl.JPAQueryFactory;
import com.querydsl.sql.SQLExpressions;
import ir.tamin.finance.payment.dto.payment.PaymentPdfReportResult;
import ir.tamin.finance.payment.dto.payment.PaymentProvinceResult;
import ir.tamin.finance.payment.dto.payment.TempPaymentProvinceResult;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.entity.QBranchEntity;
import ir.tamin.finance.payment.entity.QProvinceEntity;
import ir.tamin.finance.payment.enums.BranchType;
import ir.tamin.finance.payment.repository.payment.PaymentTableResolverProcessor;
import ir.tamin.finance.payment.repository.payment.report.BaseReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.beans.Introspector;
import java.util.List;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public abstract class ProvincesPaymentsRepository<E extends PaymentEntity> implements BaseReportRepository {

    protected final JPAQueryFactory queryFactory;
    private final PaymentTableResolverProcessor<E> resolverProcessor;


    public String getPathBuilderVariable() {
        return Introspector.decapitalize(PaymentEntity.class.getSimpleName());
    }

    public Page<PaymentProvinceResult> searchProvincesPayments(Predicate predicate, OrderSpecifier<?>[] orderSpecifiers, Pageable pageable) {
        var paymentTable = resolverProcessor.getPaymentTableResolver(getSystemType());
        var branch = QBranchEntity.branchEntity;
        var province = QProvinceEntity.provinceEntity;

        List<TempPaymentProvinceResult> tempResult = queryFactory.select(Projections.constructor(TempPaymentProvinceResult.class,
                                JPAExpressions
                                        .selectDistinct(branch.management.code)
                                        .from(branch)
                                        .where(branch.province.id.eq(province.id).and(branch.type.eq(BranchType.GENERAL_DIRECTORATE))),
                                province.name,
                                paymentTable.table().count().coalesce(0L),
                                paymentTable.amount().sum().coalesce(0L),
                                SQLExpressions.count().over().as("total_count")
                        )
                )
                .from(province)
                .leftJoin(branch).on(province.id.eq(branch.province.id))
                .leftJoin(paymentTable.table()).on(branch.id.eq(paymentTable.branch().id))
                .where(predicate)
                .groupBy(province.id, province.name)
                .orderBy(orderSpecifiers)
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .fetch();

        return new PageImpl<>(
                toPaymentProvinceResultList(tempResult),
                pageable,
                tempResult.isEmpty() ? 0 : tempResult.getFirst().totalCount()
        );
    }

    public List<PaymentPdfReportResult> searchProvincesPayments(Predicate predicate, OrderSpecifier<?>[] orderSpecifiers) {
        var paymentTable = resolverProcessor.getPaymentTableResolver(getSystemType());
        var branch = QBranchEntity.branchEntity;
        var province = QProvinceEntity.provinceEntity;

        return queryFactory.select(Projections.constructor(PaymentPdfReportResult.class,
                                JPAExpressions
                                        .selectDistinct(branch.management.code)
                                        .from(branch)
                                        .where(branch.province.id.eq(province.id).and(branch.type.eq(BranchType.GENERAL_DIRECTORATE))),
                                province.name,
                                paymentTable.table().count().coalesce(0L),
                                paymentTable.amount().sum().coalesce(0L)
                        )
                )
                .from(province)
                .leftJoin(branch).on(province.id.eq(branch.province.id))
                .leftJoin(paymentTable.table()).on(branch.id.eq(paymentTable.branch().id))
                .where(predicate)
                .groupBy(province.id, province.name)
                .orderBy(orderSpecifiers)
                .fetch();
    }

    private static List<PaymentProvinceResult> toPaymentProvinceResultList(List<TempPaymentProvinceResult> tempResult) {
        return tempResult.stream()
                .map(TempPaymentProvinceResult::toPaymentProvinceResult)
                .collect(Collectors.toList());
    }

}
