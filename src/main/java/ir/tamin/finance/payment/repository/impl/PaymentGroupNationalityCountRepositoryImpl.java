package ir.tamin.finance.payment.repository.impl;

import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import ir.tamin.finance.payment.entity.QPaymentEntity;
import ir.tamin.finance.payment.entity.QPaymentGroupDetailEntity;
import ir.tamin.finance.payment.enums.NationalityEnum;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.repository.PaymentGroupNationalityCountRepository;
import lombok.RequiredArgsConstructor;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Repository;

import java.util.List;

@RequiredArgsConstructor
@Repository
public class PaymentGroupNationalityCountRepositoryImpl implements PaymentGroupNationalityCountRepository {

    private final JPAQueryFactory queryFactory;

    @Override
    public Long count(Long paymentGroupId, NationalityEnum nationality, List<PaymentStatus> paymentStatusIn, List<PaymentStatus> paymentStatusNotIn) {
        var qPayment = QPaymentEntity.paymentEntity;
        var qPaymentDetail = QPaymentGroupDetailEntity.paymentGroupDetailEntity;

        JPAQuery<Long> query = queryFactory
                .select(qPayment.id.countDistinct())
                .from(qPaymentDetail)
                .join(qPaymentDetail.payment, qPayment)
                .where(
                        qPaymentDetail.paymentGroup.id.eq(paymentGroupId)
                );
        if (CollectionUtils.isNotEmpty(paymentStatusIn))
            query.where(qPayment.lastStatus.in(paymentStatusIn));

        if (CollectionUtils.isNotEmpty(paymentStatusNotIn))
            query.where(qPayment.lastStatus.notIn(paymentStatusNotIn));

        if (nationality.equals(NationalityEnum.IRANIAN))
            query.where(qPayment.nationality.eq(nationality.getValue()));
        else
            query.where(qPayment.nationality.ne(NationalityEnum.IRANIAN.getValue()));

        return query.fetchOne();
    }
}
