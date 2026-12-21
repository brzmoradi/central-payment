package ir.tamin.finance.payment.repository.impl;

import com.querydsl.core.Tuple;
import com.querydsl.jpa.impl.JPAQueryFactory;
import ir.tamin.finance.payment.dto.PaymentGroupCalculatorDTO;
import ir.tamin.finance.payment.dto.payment.group.PaymentStatusSummaryDTO;
import ir.tamin.finance.payment.entity.QPaymentEntity;
import ir.tamin.finance.payment.entity.QPaymentGroupDetailEntity;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.repository.PaymentGroupCalculatorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@Repository
public class PaymentGroupCalculatorRepositoryImpl implements PaymentGroupCalculatorRepository {

    private final JPAQueryFactory queryFactory;

    @Transactional(isolation = Isolation.READ_UNCOMMITTED)
    @Override
    public PaymentGroupCalculatorDTO calculatePaymentGroup(Long paymentGroupId, List<PaymentStatus> statusIn, List<PaymentStatus> statusNotIn) {
        QPaymentEntity qPaymentEntity = QPaymentEntity.paymentEntity;
        QPaymentGroupDetailEntity qPaymentGroupDetailEntity = QPaymentGroupDetailEntity.paymentGroupDetailEntity;
        var query = queryFactory.select(qPaymentEntity.count(), qPaymentEntity.amount.sum())
                .from(qPaymentEntity)
                .join(qPaymentGroupDetailEntity)
                .on(qPaymentGroupDetailEntity.payment.id.eq(qPaymentEntity.id))
                .where(qPaymentGroupDetailEntity.paymentGroup.id.eq(paymentGroupId));

        if (!CollectionUtils.isEmpty(statusIn)) {
            query.where(qPaymentEntity.lastStatus.in(statusIn));
        }

        if (!CollectionUtils.isEmpty(statusNotIn)) {
            query.where(qPaymentEntity.lastStatus.notIn(statusNotIn));
        }
        Tuple tuple = query.groupBy(qPaymentGroupDetailEntity.paymentGroup.id)
                .fetchOne();
        return toResponseCalculated(tuple);
    }

    @Override
    public PaymentGroupCalculatorDTO calculatePaymentGroupVerified(Long paymentGroupId) {
        QPaymentEntity qPaymentEntity = QPaymentEntity.paymentEntity;
        QPaymentGroupDetailEntity qPaymentGroupDetailEntity = QPaymentGroupDetailEntity.paymentGroupDetailEntity;
        var tuple = queryFactory.select(qPaymentEntity.count(), qPaymentEntity.amount.sum())
                .from(qPaymentEntity)
                .join(qPaymentGroupDetailEntity)
                .on(qPaymentGroupDetailEntity.payment.id.eq(qPaymentEntity.id))
                .where(qPaymentGroupDetailEntity.paymentGroup.id.eq(paymentGroupId)
                        .and(qPaymentEntity.lastStatus.notIn(PaymentStatus.fromCategory(PaymentStatus.Category.FAILED))))
                .groupBy(qPaymentGroupDetailEntity.paymentGroup.id)
                .fetchOne();
        return toResponseCalculated(tuple);
    }

    @Override
    public PaymentGroupCalculatorDTO calculatePaymentGroup(Long paymentGroupId) {
        QPaymentEntity qPaymentEntity = QPaymentEntity.paymentEntity;
        QPaymentGroupDetailEntity qPaymentGroupDetailEntity = QPaymentGroupDetailEntity.paymentGroupDetailEntity;
        var tuple = queryFactory.select(qPaymentEntity.count(), qPaymentEntity.amount.sum())
                .from(qPaymentEntity)
                .join(qPaymentGroupDetailEntity)
                .on(qPaymentGroupDetailEntity.payment.id.eq(qPaymentEntity.id))
                .where(qPaymentGroupDetailEntity.paymentGroup.id.eq(paymentGroupId))
                .groupBy(qPaymentGroupDetailEntity.paymentGroup.id)
                .fetchOne();
        return toResponseCalculated(tuple);
    }

    @Override
    public PaymentGroupCalculatorDTO calculatePaymentGroupNotVerified(Long paymentGroupId) {
        QPaymentEntity qPaymentEntity = QPaymentEntity.paymentEntity;
        QPaymentGroupDetailEntity qPaymentGroupDetailEntity = QPaymentGroupDetailEntity.paymentGroupDetailEntity;
        var tuple = queryFactory.select(qPaymentEntity.count(), qPaymentEntity.amount.sum())
                .from(qPaymentEntity)
                .join(qPaymentGroupDetailEntity)
                .on(qPaymentGroupDetailEntity.payment.id.eq(qPaymentEntity.id))
                .where(qPaymentGroupDetailEntity.paymentGroup.id.eq(paymentGroupId)
                        .and(qPaymentEntity.lastStatus.in(PaymentStatus.fromCategory(PaymentStatus.Category.FAILED))))
                .groupBy(qPaymentGroupDetailEntity.paymentGroup.id)
                .fetchOne();
        return toResponseCalculated(tuple);
    }

    @Override
    public Map<PaymentStatus, PaymentStatusSummaryDTO> calculatePaymentLastStatusPaymentGroupDetailSummary(Long paymentGroupId) {
        var payment = QPaymentEntity.paymentEntity;
        var qDetail = QPaymentGroupDetailEntity.paymentGroupDetailEntity;

        List<Tuple> rows = queryFactory
                .select(
                        payment.lastStatus,
                        payment.count(),
                        payment.amount.sum().coalesce(0L)
                )
                .from(payment)
                .join(qDetail).on(qDetail.payment.id.eq(payment.id))
                .where(qDetail.paymentGroup.id.eq(paymentGroupId))
                .groupBy(payment.lastStatus)
                .fetch();

        var result = new HashMap<PaymentStatus, PaymentStatusSummaryDTO>();

        for (Tuple row : rows) {
            PaymentStatus status = row.get(payment.lastStatus);
            long count = row.get(payment.count());
            long sumAmount = row.get(payment.amount.sum().coalesce(0L));

            result.put(status, new PaymentStatusSummaryDTO(count, sumAmount));
        }

        return result;
    }

    private PaymentGroupCalculatorDTO toResponseCalculated(Tuple tuple) {
        if (tuple == null) {
            return new PaymentGroupCalculatorDTO(0L, 0L);
        }
        return new PaymentGroupCalculatorDTO(tuple.get(0, Long.class), tuple.get(1, Long.class));
    }

}
