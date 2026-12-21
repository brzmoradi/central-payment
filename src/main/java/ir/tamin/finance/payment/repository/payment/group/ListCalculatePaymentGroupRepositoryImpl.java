package ir.tamin.finance.payment.repository.payment.group;

import com.querydsl.core.types.Order;
import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.PathBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import ir.tamin.finance.payment.dto.AccountNationalCodePair;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.entity.QPaymentEntity;
import ir.tamin.finance.payment.entity.QPaymentGroupDetailEntity;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.repository.TemporaryBranchRepository;
import ir.tamin.finance.payment.repository.payment.PaymentTableResolver;
import ir.tamin.finance.payment.repository.payment.PaymentTableResolverProcessor;
import lombok.RequiredArgsConstructor;
import org.hibernate.jpa.HibernateHints;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Stream;

@RequiredArgsConstructor
@Repository
public class ListCalculatePaymentGroupRepositoryImpl<E extends PaymentEntity> implements ListCalculatePaymentGroupRepository<E> {

    private final QuerydslAggregationCalculateExecutor aggregationCalculateExecutor;
    private final TemporaryBranchRepository temporaryBranchRepository;
    private final PaymentTableResolverProcessor<E> resolverProcessor;

    @Override
    public Page<E> getPaymentCalculateDetails(SystemTypeEnum systemType, boolean branchSelected, Predicate predicate, Pageable pageable) {
        PaymentTableResolver<E> resolver = resolverProcessor.getPaymentTableResolver(systemType);

        var paymentGroupDetail = QPaymentGroupDetailEntity.paymentGroupDetailEntity;

        var finalPredicate = resolver.paymentGroupDetailId().isNull()
                .and(predicate);

        if (!branchSelected) {
            finalPredicate = finalPredicate.and(temporaryBranchRepository.selectedBranches(resolver.superPaymentTable()));
        }

        var query = aggregationCalculateExecutor.getQueryFactory()
                .select(resolver.table())
                .from(resolver.table())
                .leftJoin(paymentGroupDetail)
                .on(paymentGroupDetail.payment.id.eq(resolver.id()))
                .where(finalPredicate);

        if (pageable.getSort().isSorted()) {
            PathBuilder<E> pathBuilder = new PathBuilder<>(resolver.table().getType(), resolver.table().getMetadata());
            for (Sort.Order order : pageable.getSort()) {
                Order direction = order.isAscending() ? Order.ASC : Order.DESC;
                query.orderBy(new OrderSpecifier(direction, pathBuilder.get(order.getProperty())));
            }
        }

        List<E> content = query
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .fetch();

        Long total = aggregationCalculateExecutor.getQueryFactory()
                .select(resolver.id().countDistinct())
                .from(resolver.table())
                .leftJoin(paymentGroupDetail)
                .on(paymentGroupDetail.payment.id.eq(resolver.id()))
                .where(finalPredicate)
                .fetchOne();

        return new PageImpl<>(content, pageable, total != null ? total : 0);
    }

    @Override
    public Page<E> getPaymentGroupDetails(SystemTypeEnum systemType, Long paymentGroupId, Predicate predicate, Pageable pageable) {
        var resolver = resolverProcessor.getPaymentTableResolver(systemType);

        BooleanExpression finalPredicate = resolver.paymentGroupDetailGroupId().eq(paymentGroupId)
                .and(predicate);

        Long total = aggregationCalculateExecutor.getQueryFactory()
                .select(resolver.table().count().coalesce(0L))
                .from(resolver.table())
                .join(resolver.paymentGroupDetail())
                .on(resolver.id().eq(resolver.paymentGroupDetailId()))
                .where(finalPredicate)
                .fetchOne();

        JPAQuery<? extends PaymentEntity> query = aggregationCalculateExecutor.getQueryFactory().select(resolver.table())
                .from(resolver.table())
                .join(resolver.paymentGroupDetail())
                .on(resolver.id().eq(resolver.paymentGroupDetailId()))
                .where(finalPredicate);

        if (pageable.getSort().isSorted()) {
            PathBuilder<E> pathBuilder = new PathBuilder<>(resolver.table().getType(), resolver.table().getMetadata());
            for (Sort.Order order : pageable.getSort()) {
                Order direction = order.isAscending() ? Order.ASC : Order.DESC;
                query.orderBy(new OrderSpecifier(direction, pathBuilder.get(order.getProperty())));
            }
        }

        var content = (List<E>) query
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset())
                .fetch();

        return new PageImpl<>(content, pageable, total);
    }


    @Override
    public Page<E> getPaymentsByAccountNumberAndNationalCodePairAndPaymentStatusNotIn(SystemTypeEnum systemType, Long paymentGroupId, List<AccountNationalCodePair> pairs, List<PaymentStatus> paymentStatuses) {
        var resolver = resolverProcessor.getPaymentTableResolver(systemType);

        BooleanExpression finalPredicate = resolver.paymentGroupDetailGroupId().eq(paymentGroupId)
                .and(resolver.lastStatus().notIn(paymentStatuses));

        BooleanExpression pairPredicate = buildPairPredicate(resolver.superPaymentTable(), pairs);

        if (pairPredicate != null) {
            finalPredicate = finalPredicate.and(pairPredicate);
        }

        JPAQuery<? extends PaymentEntity> query = aggregationCalculateExecutor.getQueryFactory()
                .select(resolver.table())
                .from(resolver.table())
                .join(resolver.paymentGroupDetail())
                .on(resolver.id().eq(resolver.paymentGroupDetailId()))
                .where(finalPredicate);

        var content = (List<E>) query
                .fetch();

        PageRequest pageRequest = PageRequest.ofSize(1);
        if (content != null && content.size() > 0) {
            pageRequest = PageRequest.ofSize(content.size());
        }
        return new PageImpl<>(content, pageRequest, content.size());
    }

    public BooleanExpression buildPairPredicate(QPaymentEntity payment, List<AccountNationalCodePair> pairs) {
        if (pairs == null || pairs.isEmpty()) {
            return null; // No filtering
        }

        BooleanExpression predicate = null;

        for (AccountNationalCodePair pair : pairs) {
            BooleanExpression pairPredicate = payment.accountNumber.eq(pair.accountNumber())
                    .and(payment.nationalCode.eq(pair.nationalCode()));
            predicate = predicate == null ? pairPredicate : predicate.or(pairPredicate);
        }

        return predicate;
    }

    @Override
    public PaymentTableResolver<E> getPaymentTableResolver(SystemTypeEnum systemType) {
        return this.resolverProcessor.getPaymentTableResolver(systemType);
    }

    @Transactional(readOnly = true)
    @Override
    public Stream<E> getPaymentGroupDetails(SystemTypeEnum systemType, Long paymentGroupId) {
        var tableResolver = resolverProcessor.getPaymentTableResolver(systemType);
        return aggregationCalculateExecutor.getQueryFactory()
                .select(tableResolver.table())
                .from(tableResolver.table())
                .join(tableResolver.paymentGroupDetail())
                .on(tableResolver.id().eq(tableResolver.paymentGroupDetailId()))
                .where(tableResolver.paymentGroupDetailGroupId().eq(paymentGroupId))
                .orderBy(tableResolver.paymentGroupDetailIdSpec().asc())
                .setHint(HibernateHints.HINT_FETCH_SIZE, 10000)
                .setHint(HibernateHints.HINT_READ_ONLY, true)
                .stream();
    }
}
