package ir.tamin.finance.payment.repository;

import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Predicate;
import ir.tamin.finance.payment.entity.PaymentGroupEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface PaymentGroupNativeRepository {

    Page<PaymentGroupEntity> findAll(Predicate filterPredicate, OrderSpecifier<?>[] orderSpecifiers, Pageable pageable);
    List<PaymentGroupEntity> findAll(Predicate filterPredicate, OrderSpecifier<?>[] orderSpecifiers);
}
