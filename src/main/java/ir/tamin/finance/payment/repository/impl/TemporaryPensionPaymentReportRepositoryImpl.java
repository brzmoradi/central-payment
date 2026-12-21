package ir.tamin.finance.payment.repository.impl;

import com.querydsl.jpa.impl.JPAQueryFactory;
import ir.tamin.finance.payment.entity.report.QTemporaryPensionPaymentReportEntity;
import ir.tamin.finance.payment.entity.report.TemporaryPensionPaymentReportEntity;
import ir.tamin.finance.payment.repository.report.TemporaryPensionPaymentReportRepository;

import lombok.RequiredArgsConstructor;
import org.hibernate.jpa.HibernateHints;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Stream;

@Repository
@RequiredArgsConstructor
public class TemporaryPensionPaymentReportRepositoryImpl implements TemporaryPensionPaymentReportRepository {

    private final JPAQueryFactory queryFactory;

    @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
    @Override
    public Stream<TemporaryPensionPaymentReportEntity> getAll() {
        return queryFactory.selectFrom(QTemporaryPensionPaymentReportEntity.temporaryPensionPaymentReportEntity)
                .orderBy(QTemporaryPensionPaymentReportEntity.temporaryPensionPaymentReportEntity.id.asc())
                .setHint(HibernateHints.HINT_FETCH_SIZE, 10000)
                .setHint(HibernateHints.HINT_READ_ONLY, true)
                .stream();
    }
}
