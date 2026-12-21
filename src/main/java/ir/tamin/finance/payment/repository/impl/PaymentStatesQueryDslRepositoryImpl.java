package ir.tamin.finance.payment.repository.impl;

import com.querydsl.core.Tuple;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import com.querydsl.sql.SQLExpressions;
import com.querydsl.sql.SQLQuery;
import ir.tamin.finance.payment.entity.QPaymentStatesEntity;
import ir.tamin.finance.payment.entity.QRejectedPaymentEntity;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.repository.PaymentStatesQueryDslRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class PaymentStatesQueryDslRepositoryImpl implements PaymentStatesQueryDslRepository {

    private final JPAQueryFactory jpaQueryFactory;

    @Override
    public long setStatesFromRejectedPayment(JPAQuery<Long> selectedPaymentIds, PaymentStatus paymentStatus, String createdBy, String description) {

        QPaymentStatesEntity ps = QPaymentStatesEntity.paymentStatesEntity;
        QRejectedPaymentEntity rp = QRejectedPaymentEntity.rejectedPaymentEntity;

        SQLQuery<Tuple> subQuery = SQLExpressions.select(rp.payment.id,
                        Expressions.constant(paymentStatus.name()), Expressions.constant(createdBy), Expressions.constant(description), Expressions.currentTimestamp())
                .from(rp)
                .where(rp.payment.id.in(selectedPaymentIds));

        return jpaQueryFactory
                .insert(ps)
                .columns(ps.payment.id, ps.status, ps.createdBy, ps.description, ps.createdDate)
                .select(subQuery)
                .execute();
    }
}
