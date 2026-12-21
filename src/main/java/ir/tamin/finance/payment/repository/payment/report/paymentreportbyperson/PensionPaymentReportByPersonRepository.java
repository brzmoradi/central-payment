package ir.tamin.finance.payment.repository.payment.report.paymentreportbyperson;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.jpa.impl.JPAQueryFactory;
import com.querydsl.sql.SQLExpressions;
import ir.tamin.finance.payment.dto.payment.PaymentReportByPersonResult;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.entity.QChequeEntity;
import ir.tamin.finance.payment.entity.QPaymentGroupDetailEntity;
import ir.tamin.finance.payment.entity.QPaymentGroupEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.repository.TemporaryBranchRepository;
import ir.tamin.finance.payment.repository.payment.PaymentTableResolverProcessor;
import ir.tamin.finance.payment.repository.payment.impl.PensionPaymentTableResolver;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class PensionPaymentReportByPersonRepository<E extends PaymentEntity> implements PaymentReportByPersonRepository {
    private final JPAQueryFactory queryFactory;
    private final PaymentTableResolverProcessor<E> resolverProcessor;
    private final TemporaryBranchRepository temporaryBranchRepository;

    public <R extends PaymentReportByPersonResult> Page<R> searchPaymentsByPerson(Predicate predicate,
                                                                                  Pageable pageable,
                                                                                  Class<R> resultType) {
        var paymentTable = (PensionPaymentTableResolver) resolverProcessor.getPaymentTableResolver(getSystemType());
        var paymentGroupDetail = QPaymentGroupDetailEntity.paymentGroupDetailEntity;
        var paymentGroup = QPaymentGroupEntity.paymentGroupEntity;
        var cheque = QChequeEntity.chequeEntity;
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        addBranchIdsToConditionsIfNeeded(predicate, booleanBuilder, paymentTable);

        List<R> result = queryFactory
                .select(Projections.constructor(resultType,
                        paymentTable.insuranceNumber(),
                        paymentTable.firstName(),
                        paymentTable.lastName(),
                        paymentTable.nationality(),
                        paymentTable.nationalCode(),
                        paymentTable.province().name,
                        paymentTable.branch().name,
                        paymentTable.calculateStartDate(),
                        paymentTable.calculateEndDate(),
                        paymentTable.amount(),
                        paymentTable.subSystemType().title,
                        paymentTable.bank().title,
                        paymentTable.accountNumber(),
                        paymentTable.lastStatus(),
                        cheque.chequeNumber,
                        cheque.chequeDate,
                        paymentTable.referenceId(),
                        paymentTable.referenceDate(),
                        SQLExpressions.count().over().as("total_count"),
                        paymentTable.pensionerNumber(),
                        paymentTable.coworker()
                ))
                .from(paymentTable.table())
                .leftJoin(paymentGroupDetail)
                .on(paymentTable.id().eq(paymentGroupDetail.payment.id))
                .leftJoin(paymentGroup)
                .on(paymentGroup.id.eq(paymentGroupDetail.paymentGroup.id))
                .leftJoin(cheque)
                .on(cheque.id.eq(paymentGroup.cheque.id))
                .where(booleanBuilder)
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .fetch();

        var total = result.isEmpty() ? 0 : result.getFirst().getTotalCount();

        return new PageImpl<>(result, pageable, total);
    }

    private void addBranchIdsToConditionsIfNeeded(Predicate predicate, BooleanBuilder builder, PensionPaymentTableResolver paymentTable) {
        if (predicate != null && temporaryBranchRepository.existsAnyBranch()) {
            builder.and(predicate);
            builder.and(temporaryBranchRepository.selectedBranches(paymentTable.superPaymentTable()));
        } else if (predicate != null) {
            builder.and(predicate);
        }
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }
}
