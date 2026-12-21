package ir.tamin.finance.payment.repository;

import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Predicate;
import ir.tamin.finance.payment.dto.bank.BankRejectedPensionPaymentDTO;
import ir.tamin.finance.payment.dto.payment.CalculatePaymentWithPredicateResult;
import ir.tamin.finance.payment.entity.PaymentEntity;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PaymentRetrieveRepository<E extends PaymentEntity> {
    Page<E> findAllByPredicate(SystemTypeEnum systemType, Predicate filterPredicate, OrderSpecifier<?>[] orderSpecifiers, Pageable pageable);

    Page<E> findAllByPredicate(SystemTypeEnum systemType, Integer systemTypeId, PaymentStatus lastStatus, BankRejectedPensionPaymentDTO dto);

    CalculatePaymentWithPredicateResult calculateByPredicate(SystemTypeEnum systemType, Predicate filterPredicate);

}
