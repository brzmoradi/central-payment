package ir.tamin.finance.payment.repository;

import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.enums.NationalityEnum;
import ir.tamin.finance.payment.enums.PaymentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.stream.Stream;

public interface PaymentNativeRepository {
    Page<PaymentEntity> findPaymentsByGroupIdAndNationality(Long groupId, Predicate filterPredicate, OrderSpecifier<?>[] orderSpecifiers, Pageable pageable);

    Stream<PaymentEntity> findPaymentsByGroupIdAndNationality(Long groupId, NationalityEnum nationality);

    Stream<PaymentEntity> findPaymentsByGroupId(Long groupId);

    long updatePaymentLastStatus(JPAQuery<Long> selectedPaymentIds, PaymentStatus paymentStatus , String updatedBy);

}
