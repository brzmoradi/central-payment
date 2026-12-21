package ir.tamin.finance.payment.repository.payment.group;

import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.impl.JPAQueryFactory;
import com.querydsl.sql.SQLExpressions;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.repository.TemporaryBranchRepository;
import ir.tamin.finance.payment.repository.payment.PaymentTableResolver;
import ir.tamin.finance.payment.repository.payment.PaymentTableResolverProcessor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Repository
@RequiredArgsConstructor
public class CreatePaymentGroupDetailRepositoryImpl<E extends PaymentEntity> implements CreatePaymentGroupDetailRepository<E> {

    private final PaymentTableResolverProcessor<E> resolverProcessor;
    private final TemporaryBranchRepository temporaryBranchRepository;
    private final JPAQueryFactory queryFactory;

    @Transactional(propagation = Propagation.MANDATORY)
    @Override
    public long createList(SystemTypeEnum systemTypeEnum, Integer bankId, BooleanExpression predicated, Long paymentGroupId, String depositAccountNumber , boolean branchSelected) {
        PaymentTableResolver<E> paymentTableResolver = resolverProcessor.getPaymentTableResolver(systemTypeEnum);
        BooleanExpression bankSelect = null;

        if (depositAccountNumber == null) {
            bankSelect = paymentTableResolver.bankId().eq(bankId);
        }

        var finalPredicate = paymentTableResolver.paymentGroupDetailGroupId().isNull()
                .and(predicated)
                .and(bankSelect);

        if (branchSelected) {
            finalPredicate = finalPredicate.and(temporaryBranchRepository.selectedBranches(paymentTableResolver.superPaymentTable()));
        }

        var subQuery = SQLExpressions.select(
                        paymentTableResolver.id(),
                        Expressions.constant(paymentGroupId),
                        depositAccountNumber != null ?
                                Expressions.constant(depositAccountNumber) : Expressions.nullExpression()
                )
                .from(paymentTableResolver.table())
                .leftJoin(paymentTableResolver.paymentGroupDetail())
                .on(paymentTableResolver.id().eq(paymentTableResolver.paymentGroupDetailId()))
                .where(finalPredicate);

        return queryFactory
                .insert(paymentTableResolver.paymentGroupDetail())
                .columns(paymentTableResolver.paymentGroupDetailId(),
                        paymentTableResolver.paymentGroupDetailGroupId(),
                        paymentTableResolver.paymentGroupDetailGroupDepositAccountNumber())
                .select(subQuery)
                .execute();
    }
}
