package ir.tamin.finance.payment.repository.payment.impl;

import com.querydsl.core.types.Projections;
import com.querydsl.jpa.impl.JPAQueryFactory;
import ir.tamin.finance.payment.dto.payment.PaymentSpecificDTO;
import ir.tamin.finance.payment.entity.QPaymentEntity;
import ir.tamin.finance.payment.entity.QPaymentGroupDetailEntity;
import ir.tamin.finance.payment.repository.payment.PaymentSpecificReferenceGetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class PaymentSpecificReferenceGetRepositoryImpl implements PaymentSpecificReferenceGetRepository {

    private final JPAQueryFactory queryFactory;

    @Override
    public PaymentSpecificDTO getPaymentSpecificByReferenceIdAndSystemTypeId(String referenceId, Integer systemTypeId) {
        var paymentEntity = QPaymentEntity.paymentEntity;
        var paymentGroupDetailEntity = QPaymentGroupDetailEntity.paymentGroupDetailEntity;

        return queryFactory.select(Projections.constructor(PaymentSpecificDTO.class,
                        paymentEntity.id,
                        paymentGroupDetailEntity.paymentGroup.id,
                        paymentEntity.referencedPayment.system.id))
                .from(paymentEntity)
                .leftJoin(paymentEntity.groupDetail, paymentGroupDetailEntity)
                .where(paymentEntity.referenceId.eq(referenceId)
                        .and(paymentEntity.referencedPayment.system.id.eq(systemTypeId))
                )
                .fetchOne();
    }
}
