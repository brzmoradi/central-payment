package ir.tamin.finance.payment.repository.impl;

import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.entity.QPaymentEntity;
import ir.tamin.finance.payment.entity.QPaymentGroupDetailEntity;
import ir.tamin.finance.payment.enums.NationalityEnum;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.repository.PaymentNativeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.stream.Stream;

@Repository
@RequiredArgsConstructor
public class PaymentNativeRepositoryImpl implements PaymentNativeRepository {
    private final JPAQueryFactory queryFactory;

    @Override
    public Page<PaymentEntity> findPaymentsByGroupIdAndNationality(Long groupId, Predicate filterPredicate, OrderSpecifier<?>[] orderSpecifiers, Pageable pageable) {
        QPaymentEntity payment = QPaymentEntity.paymentEntity;
        QPaymentGroupDetailEntity groupDetail = QPaymentGroupDetailEntity.paymentGroupDetailEntity;

        JPAQuery<PaymentEntity> query = queryFactory
                .select(payment)
                .from(payment)
                .join(groupDetail)
                .on(payment.id.eq(groupDetail.payment.id))
                .where(filterPredicate)
                .where(groupDetail.paymentGroup.id.eq(groupId));

        if (orderSpecifiers != null && orderSpecifiers.length > 0) {
            query.orderBy(orderSpecifiers);
        }

        var count = query
                .clone()
                .select(payment.count())
                .fetchOne();

        var fetchedEntity = query
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .fetch();

        return new PageImpl<>(fetchedEntity, pageable, count);
    }

    @Transactional(readOnly = true)
    @Override
    public Stream<PaymentEntity> findPaymentsByGroupIdAndNationality(Long groupId, NationalityEnum nationality) {

        QPaymentEntity payment = QPaymentEntity.paymentEntity;
        QPaymentGroupDetailEntity groupDetail = QPaymentGroupDetailEntity.paymentGroupDetailEntity;

        JPAQuery<PaymentEntity> query = queryFactory
                .select(payment)
                .from(payment)
                .join(groupDetail)
                .on(payment.id.eq(groupDetail.payment.id))
                .where(payment.groupDetail.paymentGroup.id.eq(groupId)
                        .and(payment.lastStatus.notIn(PaymentStatus.fromCategory(PaymentStatus.Category.FAILED)))
                );

        if (nationality != null && !nationality.equals(NationalityEnum.IRANIAN)) {
            query.where(payment.nationality.ne(NationalityEnum.IRANIAN.getValue()));
        }

        return query.stream();
    }

    @Override
    public long updatePaymentLastStatus(JPAQuery<Long> selectedPaymentIds, PaymentStatus paymentStatus, String updatedBy) {
        return queryFactory.update(QPaymentEntity.paymentEntity)
                .set(QPaymentEntity.paymentEntity.lastStatus, paymentStatus)
                .set(QPaymentEntity.paymentEntity.updatedBy, updatedBy)
                .set(QPaymentEntity.paymentEntity.updatedDate, LocalDateTime.now())
                .where(QPaymentEntity.paymentEntity.id.in(selectedPaymentIds))
                .execute();
    }

    @Transactional(readOnly = true)
    @Override
    public Stream<PaymentEntity> findPaymentsByGroupId(Long groupId) {

        QPaymentEntity payment = QPaymentEntity.paymentEntity;
        QPaymentGroupDetailEntity groupDetail = QPaymentGroupDetailEntity.paymentGroupDetailEntity;

        JPAQuery<PaymentEntity> query = queryFactory
                .select(payment)
                .from(groupDetail)
                .join(groupDetail.payment, payment)
                .where(
                        groupDetail.paymentGroup.id.eq(groupId)
                                .and(payment.lastStatus.notIn(
                                        PaymentStatus.fromCategory(PaymentStatus.Category.FAILED)
                                ))
                ).setHint("org.hibernate.fetchSize", 10000);
        return query.stream();
    }
}
