package ir.tamin.finance.payment.repository.impl.customerclub;

import com.querydsl.jpa.impl.JPAQueryFactory;
import ir.tamin.finance.payment.entity.report.QTemporaryCustomerClubPaymentReportEntity;
import ir.tamin.finance.payment.entity.report.TemporaryCustomerClubPaymentReportEntity;
import ir.tamin.finance.payment.repository.report.customerclub.TemporaryCustomerClubPaymentReportRepository;
import lombok.RequiredArgsConstructor;
import org.hibernate.jpa.HibernateHints;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Stream;

@Repository
@RequiredArgsConstructor
public class TemporaryCustomerClubPaymentReportRepositoryImpl implements TemporaryCustomerClubPaymentReportRepository {

    private final JPAQueryFactory queryFactory;

    @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
    @Override
    public Stream<TemporaryCustomerClubPaymentReportEntity> getAll() {
        return queryFactory.selectFrom(QTemporaryCustomerClubPaymentReportEntity.temporaryCustomerClubPaymentReportEntity)
                .orderBy(QTemporaryCustomerClubPaymentReportEntity.temporaryCustomerClubPaymentReportEntity.id.asc())
                .setHint(HibernateHints.HINT_FETCH_SIZE, 10000)
                .setHint(HibernateHints.HINT_READ_ONLY, true)
                .stream().parallel();
    }
}
