package ir.tamin.finance.payment.repository.impl;

import com.querydsl.core.Tuple;
import com.querydsl.jpa.impl.JPAQueryFactory;
import ir.tamin.finance.payment.dto.payment.CalculatePaymentGroupForPaymentFileDTO;
import ir.tamin.finance.payment.entity.QPaymentEntity;
import ir.tamin.finance.payment.entity.QPaymentGroupDetailEntity;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.repository.CalculatePaymentGroupForPaymentFileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class CalculatePaymentGroupForPaymentFileRepositoryImpl implements CalculatePaymentGroupForPaymentFileRepository {

    private final JPAQueryFactory queryFactory;

    @Override
    public CalculatePaymentGroupForPaymentFileDTO calculatePaymentGroupForPaymentFile(Long paymentGroupId, Integer systemTypeId) {

        QPaymentEntity qPaymentEntity = QPaymentEntity.paymentEntity;
        QPaymentGroupDetailEntity qPaymentGroupDetailEntity = QPaymentGroupDetailEntity.paymentGroupDetailEntity;

        Tuple tuple = queryFactory.select(qPaymentEntity.id.count(), qPaymentEntity.amount.sum().coalesce(0L))
                .from(qPaymentEntity)
                .join(qPaymentGroupDetailEntity).on(qPaymentEntity.id.eq(qPaymentGroupDetailEntity.payment.id))
                .where(qPaymentGroupDetailEntity.paymentGroup.id.eq(paymentGroupId)
                        .and(qPaymentEntity.referencedPayment.system.id.eq(systemTypeId))
                        .and(qPaymentEntity.lastStatus.eq(PaymentStatus.SYSTEM_VERIFIED)))
                .fetchOne();

        if (tuple == null) {
            return new CalculatePaymentGroupForPaymentFileDTO(0L, 0L);
        }

        Long count = tuple.get(qPaymentEntity.id.count());
        Long sumAmount = tuple.get(qPaymentEntity.amount.sum().coalesce(0L));

        return new CalculatePaymentGroupForPaymentFileDTO(
                count == null ? 0L : count,
                sumAmount == null ? 0L : sumAmount
        );
    }
}
