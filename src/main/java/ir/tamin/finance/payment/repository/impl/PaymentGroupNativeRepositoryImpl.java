package ir.tamin.finance.payment.repository.impl;

import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import ir.tamin.finance.payment.entity.PaymentGroupEntity;
import ir.tamin.finance.payment.entity.QAggregateAccountSettingEntity;
import ir.tamin.finance.payment.entity.QBankEntity;
import ir.tamin.finance.payment.entity.QChequeEntity;
import ir.tamin.finance.payment.entity.QPaymentGroupEntity;
import ir.tamin.finance.payment.entity.QSystemTypeEntity;
import ir.tamin.finance.payment.repository.PaymentGroupNativeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class PaymentGroupNativeRepositoryImpl implements PaymentGroupNativeRepository {
    private final JPAQueryFactory queryFactory;

    @Override
    public Page<PaymentGroupEntity> findAll(Predicate predicate, OrderSpecifier<?>[] orderSpecifiers, Pageable pageable) {
        QPaymentGroupEntity paymentGroupEntity = QPaymentGroupEntity.paymentGroupEntity;
        QChequeEntity chequeEntity = QChequeEntity.chequeEntity;
        QAggregateAccountSettingEntity aggregateAccountSetting = QAggregateAccountSettingEntity.aggregateAccountSettingEntity;
        QBankEntity bankEntity = QBankEntity.bankEntity;
        QSystemTypeEntity systemType = QSystemTypeEntity.systemTypeEntity;

        Long totalCount = queryFactory
                .select(paymentGroupEntity.count())
                .from(paymentGroupEntity)
                .where(predicate)
                .fetchOne();

        List<PaymentGroupEntity> entityList = queryFactory
                .select(paymentGroupEntity).distinct()
                .from(paymentGroupEntity)
                .leftJoin(paymentGroupEntity.cheque, chequeEntity).fetchJoin()
                .leftJoin(paymentGroupEntity.aggregateAccountSetting, aggregateAccountSetting).fetchJoin()
                .leftJoin(aggregateAccountSetting.bank, bankEntity).fetchJoin()
                .leftJoin(aggregateAccountSetting.systemType, systemType).fetchJoin()
                .where(predicate)
                .orderBy(orderSpecifiers)
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .fetch();

        return new PageImpl<>(entityList, pageable, totalCount);
    }

    @Override
    public List<PaymentGroupEntity> findAll(Predicate predicate, OrderSpecifier<?>[] orderSpecifiers) {
        var paymentGroupEntity = QPaymentGroupEntity.paymentGroupEntity;
        var chequeEntity = QChequeEntity.chequeEntity;
        return queryFactory
                .select(paymentGroupEntity)
                .from(paymentGroupEntity)
                .leftJoin(chequeEntity)
                .on(paymentGroupEntity.id.eq(chequeEntity.paymentGroup.id))
                .where(predicate)
                .orderBy(orderSpecifiers)
                .fetch();
    }
}
