package ir.tamin.finance.payment.repository.payment.impl;

import com.querydsl.jpa.impl.JPAQueryFactory;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.repository.payment.PaymentReferenceGetRepository;
import ir.tamin.finance.payment.repository.payment.PaymentTableResolverProcessor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@RequiredArgsConstructor
@Repository
public class PaymentReferenceGetRepositoryImpl<E extends PaymentEntity> implements PaymentReferenceGetRepository<E> {
    private final PaymentTableResolverProcessor<E> tableResolver;
    private final JPAQueryFactory queryFactory;

    @Override
    public Optional<E> getByReferenceIdAndSystemTypeId(String referenceId, Integer systemTypeId, SystemTypeEnum systemType) {
        var table = tableResolver.getPaymentTableResolver(systemType);
        return Optional.ofNullable(queryFactory.select(table.table())
                .from(table.table())
                .where(table.superPaymentTable().referenceId.eq(referenceId)
                        .and(table.superPaymentTable().referencedPayment.system.id.eq(systemTypeId)))
                .fetchFirst());
    }
}
