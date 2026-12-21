package ir.tamin.finance.payment.repository.impl;

import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.jpa.impl.JPAQueryFactory;
import com.querydsl.sql.SQLExpressions;
import ir.tamin.finance.payment.dto.rejectedpayment.PensionRejectedPaymentGetAllResult;
import ir.tamin.finance.payment.dto.rejectedpayment.TempRejectedPensionPaymentGetAllResult;
import ir.tamin.finance.payment.entity.PensionPaymentEntity;
import ir.tamin.finance.payment.entity.QBankEntity;
import ir.tamin.finance.payment.entity.QBranchEntity;
import ir.tamin.finance.payment.entity.QPaymentGroupDetailEntity;
import ir.tamin.finance.payment.entity.QRejectedPaymentEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.repository.RejectedPaymentNativeRepository;
import ir.tamin.finance.payment.repository.payment.PaymentTableResolverProcessor;
import ir.tamin.finance.payment.repository.payment.impl.PensionPaymentTableResolver;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class RejectedPensionPaymentNativeRepository extends RejectedPaymentNativeRepository<PensionPaymentEntity, PensionRejectedPaymentGetAllResult> {
    public RejectedPensionPaymentNativeRepository(JPAQueryFactory queryFactory, PaymentTableResolverProcessor<PensionPaymentEntity> resolverProcessor) {

        super(queryFactory, resolverProcessor,
                temp -> TempRejectedPensionPaymentGetAllResult.toRejectedPensionPaymentGetAllResult((TempRejectedPensionPaymentGetAllResult) temp)
        );
    }

    @Override
    public SystemTypeEnum getSystemType() {
        return SystemTypeEnum.PENSION;
    }

    @Override
    public Page<PensionRejectedPaymentGetAllResult> findAllRejectedPayments(Integer systemTypeId, Predicate predicate, OrderSpecifier<?>[] orderSpecifiers, Pageable pageable) {
        var rejectedPayment = QRejectedPaymentEntity.rejectedPaymentEntity;
        var paymentTable = (PensionPaymentTableResolver) resolverProcessor.getPaymentTableResolver(getSystemType());
        var paymentGroupDetail = QPaymentGroupDetailEntity.paymentGroupDetailEntity;
        var bank = QBankEntity.bankEntity;
        var branch = QBranchEntity.branchEntity;

        List<TempRejectedPensionPaymentGetAllResult> tempResult = queryFactory.select(Projections.constructor(TempRejectedPensionPaymentGetAllResult.class,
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
                                SQLExpressions.count().over().as("total_count"),
                                paymentTable.pensionerNumber()
                        )
                )
                .from(rejectedPayment)
                .join(paymentTable.table()).on(rejectedPayment.payment.id.eq(paymentTable.id()))
                .leftJoin(paymentGroupDetail)
                .on(paymentGroupDetail.payment.id.eq(paymentTable.id()))
                .leftJoin(bank).on(paymentTable.bank().id.eq(bank.id))
                .leftJoin(branch).on(paymentTable.branch().id.eq(branch.id))
                .where(predicate)
                .orderBy(orderSpecifiers)
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .fetch();

        return new PageImpl<>(
                tempResult.stream().map(this::map).toList(),
                pageable,
                tempResult.isEmpty() ? 0 : tempResult.getFirst().getTotalCount()
        );
    }

    private PensionRejectedPaymentGetAllResult map(TempRejectedPensionPaymentGetAllResult temp) {
        return TempRejectedPensionPaymentGetAllResult.toRejectedPensionPaymentGetAllResult(temp);
    }

}
