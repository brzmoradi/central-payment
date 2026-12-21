package ir.tamin.finance.payment.repository;

import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Predicate;
import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentCalculateDTO;
import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentDTO;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface RejectedPaymentNativeQueryRepository<R extends RejectedPaymentDTO> {
    Page<R> get(Integer systemTypeId, Predicate predicate, OrderSpecifier<?>[] orderSpecifiers, Pageable pageable);

    SystemTypeEnum getSystemType();

    RejectedPaymentCalculateDTO calculate(Integer systemTypeId, Predicate predicate);

    RejectedPaymentCalculateDTO calculateByGroupId(Integer systemTypeId, Long paymentGroupId, Predicate predicate);
}
