package ir.tamin.finance.payment.repository.impl;

import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQueryFactory;
import ir.tamin.finance.payment.dto.AccountNationalCodePair;
import ir.tamin.finance.payment.dto.bank.BankRejectedPensionPaymentDTO;
import ir.tamin.finance.payment.dto.payment.CalculatePaymentWithPredicateResult;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.entity.QPaymentEntity;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.repository.PaymentRetrieveRepository;
import ir.tamin.finance.payment.repository.payment.PaymentTableResolverProcessor;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;

@RequiredArgsConstructor
@Repository
public class PaymentRetrieveRepositoryImpl<E extends PaymentEntity> implements PaymentRetrieveRepository<E> {
    private final JPAQueryFactory queryFactory;
    private final PaymentTableResolverProcessor<E> resolverProcessor;

    @Override
    public Page<E> findAllByPredicate(SystemTypeEnum systemType,
                                      Predicate filterPredicate,
                                      OrderSpecifier<?>[] orderSpecifiers,
                                      Pageable pageable) {

        var tableResolver = resolverProcessor.getPaymentTableResolver(systemType);
        var query = queryFactory.selectFrom(tableResolver.table())
                .where(filterPredicate);

        var totalCount = query.clone()
                .select(tableResolver.table().count())
                .fetchOne();

        var fetchList = query
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .fetch();

        return new PageImpl<>(fetchList, pageable, totalCount);
    }

    @Override
    public Page<E> findAllByPredicate(SystemTypeEnum systemType, Integer systemTypeId, PaymentStatus lastStatus, BankRejectedPensionPaymentDTO dto) {

        var tableResolver = resolverProcessor.getPaymentTableResolver(systemType);

        BooleanExpression predicate = buildPairPredicate(tableResolver.superPaymentTable(), dto.getAccountNationalCodePairs());

        predicate.and(tableResolver.systemTypeId()
                        .eq(systemTypeId))
                .and(tableResolver.systemTypeId().eq(systemTypeId))
                .and(tableResolver.lastStatus().eq(lastStatus));

        if (dto.getEffectivePersianDate() != null) {
            predicate = predicate.and(tableResolver.superPaymentTable().effectivePersianDate.eq(dto.getEffectivePersianDate()));
        }

        if (dto.getPeriodPersianMonthDate() != null) {
            predicate = predicate.and(tableResolver.superPaymentTable().periodPersianMonthDate.eq(dto.getPeriodPersianMonthDate()));
        }

        var query = queryFactory.selectFrom(tableResolver.table())
                .where(predicate);
        Long totalCount = query.clone().select(tableResolver.table().count()).fetchOne();

        List<E> list = query.fetch();
        return new PageImpl<>(list, PageRequest.of(0, totalCount.intValue()==0?1:totalCount.intValue()), totalCount);
    }

    @Override
    public CalculatePaymentWithPredicateResult calculateByPredicate(SystemTypeEnum systemType, Predicate filterPredicate) {
        var tableResolver = resolverProcessor.getPaymentTableResolver(systemType);
        var tuple = queryFactory
                .select(tableResolver.table().count(),
                        tableResolver.amount().sum().coalesce(0L))
                .where(filterPredicate)
                .from(tableResolver.table())
                .fetchOne();

        long count = tuple.get(tableResolver.table().count());
        long sumAmount = tuple.get(tableResolver.amount().sum().coalesce(0L));

        return new CalculatePaymentWithPredicateResult(count, sumAmount);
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
}
