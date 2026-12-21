package ir.tamin.finance.payment.repository.impl;

import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import com.querydsl.sql.SQLExpressions;
import ir.tamin.finance.payment.entity.QPaymentGroupDetailEntity;
import ir.tamin.finance.payment.entity.QPensionPaymentEntity;
import ir.tamin.finance.payment.repository.PaymentGroupDetailRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class PaymentGroupDetailRepositoryImpl implements PaymentGroupDetailRepository {
    private final JPAQueryFactory queryFactory;

    @Transactional(propagation = Propagation.MANDATORY)
    @Override
    public long deleteByPaymentGroupId(Long paymentGroupId) {
        QPaymentGroupDetailEntity paymentDetail = QPaymentGroupDetailEntity.paymentGroupDetailEntity;
        return queryFactory.delete(paymentDetail).where(paymentDetail.paymentGroup.id.eq(paymentGroupId)).execute();
    }

    @Transactional(propagation = Propagation.MANDATORY)
    @Override
    public long deletePaymentFromPaymentDetailGroup(Long paymentId, Long paymentGroupId) {
        QPaymentGroupDetailEntity paymentDetail = QPaymentGroupDetailEntity.paymentGroupDetailEntity;
        return queryFactory.delete(paymentDetail)
                .where(paymentDetail.payment.id.eq(paymentId)
                        .and(paymentDetail.paymentGroup.id.eq(paymentGroupId)))
                .execute();
    }

    @Transactional(propagation = Propagation.MANDATORY)
    @Override
    public long deletePaymentFromPaymentDetailGroup(JPAQuery<Long> selectedPaymentIds, Long paymentGroupId) {
        QPaymentGroupDetailEntity paymentDetail = QPaymentGroupDetailEntity.paymentGroupDetailEntity;
        return queryFactory.delete(paymentDetail)
                .where(paymentDetail.payment.id.in(selectedPaymentIds)
                        .and(paymentDetail.paymentGroup.id.eq(paymentGroupId)))
                .execute();
    }

    @Override
    public long insertPaymentsTOPaymentDetails(Long paymentGroupId, Integer bankId, List<Integer> durate,  BooleanExpression booleanExpression) {

        //todo : set duration payment for index
        QPensionPaymentEntity pensionPayment = QPensionPaymentEntity.pensionPaymentEntity;
        QPaymentGroupDetailEntity paymentDetail = QPaymentGroupDetailEntity.paymentGroupDetailEntity;
        BooleanExpression whereCluase = paymentDetail.payment.id.isNull().and(booleanExpression).and(pensionPayment.referencedPayment.bank.id.eq(bankId));

        var subQuery = SQLExpressions.select(
                        pensionPayment.id,
                        Expressions.constant(paymentGroupId)
                )
                .from(pensionPayment)
                .leftJoin(paymentDetail)
                .on(pensionPayment.id.eq(paymentDetail.payment.id))
                .where(whereCluase);

       return queryFactory
                .insert(paymentDetail)
                .columns(paymentDetail.payment.id, paymentDetail.paymentGroup.id)
                .select(subQuery)
                .execute();
    }
}
