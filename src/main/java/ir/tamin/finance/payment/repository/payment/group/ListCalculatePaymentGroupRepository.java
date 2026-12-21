package ir.tamin.finance.payment.repository.payment.group;

import com.querydsl.core.types.Predicate;
import ir.tamin.finance.payment.dto.AccountNationalCodePair;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.repository.payment.PaymentTableResolver;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.stream.Stream;


public interface ListCalculatePaymentGroupRepository<E extends PaymentEntity> {
    Page<E> getPaymentCalculateDetails(SystemTypeEnum systemType, boolean branchSelected, Predicate predicate, Pageable pageable);

    Page<E> getPaymentGroupDetails(SystemTypeEnum systemType, Long paymentGroupId, Predicate predicate, Pageable pageable);


    Stream<E> getPaymentGroupDetails(SystemTypeEnum systemType, Long paymentGroupId);

    PaymentTableResolver<E> getPaymentTableResolver(SystemTypeEnum systemType);

    Page<E> getPaymentsByAccountNumberAndNationalCodePairAndPaymentStatusNotIn(SystemTypeEnum systemType, Long paymentGroupId, List<AccountNationalCodePair> pairs, List<PaymentStatus> paymentStatuses);

}
