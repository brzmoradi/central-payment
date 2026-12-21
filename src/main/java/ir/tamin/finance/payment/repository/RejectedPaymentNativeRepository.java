package ir.tamin.finance.payment.repository;

import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.jpa.impl.JPAQueryFactory;
import com.querydsl.sql.SQLExpressions;
import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentGetAllResult;
import ir.tamin.finance.payment.dto.rejectedpayment.TempRejectedPaymentGetAllResult;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.entity.QBankEntity;
import ir.tamin.finance.payment.entity.QBranchEntity;
import ir.tamin.finance.payment.entity.QPaymentGroupDetailEntity;
import ir.tamin.finance.payment.entity.QRejectedPaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.repository.payment.PaymentTableResolverProcessor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.function.Function;

@Repository
public abstract class RejectedPaymentNativeRepository<E extends PaymentEntity, R extends RejectedPaymentGetAllResult> {
    protected final JPAQueryFactory queryFactory;
    protected final PaymentTableResolverProcessor<E> resolverProcessor;
    private final Function<TempRejectedPaymentGetAllResult, R> mapper;

    @SuppressWarnings("unchecked")
    protected RejectedPaymentNativeRepository(JPAQueryFactory queryFactory, PaymentTableResolverProcessor<E> resolverProcessor) {
        this(queryFactory, resolverProcessor, temp -> (R) TempRejectedPaymentGetAllResult.toRejectedPaymentGetAllResult(temp));
    }

    protected RejectedPaymentNativeRepository(JPAQueryFactory queryFactory, PaymentTableResolverProcessor<E> resolverProcessor,
                                              Function<TempRejectedPaymentGetAllResult, R> mapper) {
        this.queryFactory = queryFactory;
        this.resolverProcessor = resolverProcessor;
        this.mapper = mapper;
    }

    public abstract SystemTypeEnum getSystemType();

    public Page<R> findAllRejectedPayments(Integer systemTypeId ,Predicate predicate, OrderSpecifier<?>[] orderSpecifiers, Pageable pageable) {
        var rejectedPayment = QRejectedPaymentEntity.rejectedPaymentEntity;
        var paymentTable = resolverProcessor.getPaymentTableResolver(getSystemType());
        var paymentGroupDetail = QPaymentGroupDetailEntity.paymentGroupDetailEntity;
        var bank = QBankEntity.bankEntity;
        var branch = QBranchEntity.branchEntity;

        List<TempRejectedPaymentGetAllResult> tempResult = queryFactory.select(
                        Projections.constructor(
                                TempRejectedPaymentGetAllResult.class,
                                rejectedPayment.id,
                                paymentTable.id(),
                                paymentTable.insuranceNumber(),
                                branch.name,
                                paymentTable.amount(),
                                paymentTable.accountNumber(),
                                paymentTable.createdDate(),
                                bank.code,
                                bank.title,
                                paymentTable.firstName(),
                                paymentTable.lastName(),
                                paymentTable.nationalCode(),
                                paymentTable.nationality(),
                                paymentTable.referenceId(),
                                paymentTable.lastStatus(),
                                rejectedPayment.paymentGroup.id,
                                rejectedPayment.rejectType,
                                rejectedPayment.description,
                                SQLExpressions.count().over().as("total_count")
                        ))
                .from(rejectedPayment)
                .join(paymentTable.table())
                .on(rejectedPayment.payment.id.eq(paymentTable.id()))
                .leftJoin(paymentGroupDetail)
                .on(paymentGroupDetail.payment.id.eq(paymentTable.id()))
                .leftJoin(bank)
                .on(paymentTable.bank().id.eq(bank.id))
                .leftJoin(branch)
                .on(paymentTable.branch().id.eq(branch.id))
                .where(predicate)
                .where(paymentTable.systemTypeId().eq(systemTypeId))
                .orderBy(orderSpecifiers)
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .fetch();

        return new PageImpl<>(tempResult.stream()
                .map(mapper)
                .toList(),
                pageable, tempResult.isEmpty() ? 0 : tempResult.getFirst().getTotalCount()
        );
    }
}