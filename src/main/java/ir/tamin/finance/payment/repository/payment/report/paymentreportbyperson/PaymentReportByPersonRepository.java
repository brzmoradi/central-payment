package ir.tamin.finance.payment.repository.payment.report.paymentreportbyperson;

import com.querydsl.core.types.Predicate;
import ir.tamin.finance.payment.dto.payment.PaymentReportByPersonResult;
import ir.tamin.finance.payment.repository.payment.report.BaseReportRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PaymentReportByPersonRepository extends BaseReportRepository {

    <R extends PaymentReportByPersonResult> Page<R> searchPaymentsByPerson(Predicate predicate,
                                                                           Pageable pageable,
                                                                           Class<R> resultType);
}
