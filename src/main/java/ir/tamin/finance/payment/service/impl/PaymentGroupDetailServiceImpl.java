package ir.tamin.finance.payment.service.impl;

import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQuery;
import ir.tamin.finance.payment.repository.PaymentGroupDetailRepository;
import ir.tamin.finance.payment.service.PaymentGroupDetailService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentGroupDetailServiceImpl implements PaymentGroupDetailService {

    private final PaymentGroupDetailRepository paymentGroupDetailRepository;


    @Override
    public long deletePaymentsDetailByPaymentGroupId(Long paymentGroupId) {
        return paymentGroupDetailRepository.deleteByPaymentGroupId(paymentGroupId);
    }

    @Override
    public long deletePaymentFromPaymentGroupDetail(Long paymentId, Long paymentGroupId) {
        return paymentGroupDetailRepository.deletePaymentFromPaymentDetailGroup(paymentId, paymentGroupId);
    }

    @Override
    public long deletePaymentFromPaymentDetailGroup(JPAQuery<Long> selectedPaymentIds, Long paymentGroupId) {
        return paymentGroupDetailRepository.deletePaymentFromPaymentDetailGroup(selectedPaymentIds, paymentGroupId);
    }

    @Override
    public long insertPaymentsTOPaymentDetails(Long paymentGroupId, Integer bankId, List<Integer> durate, BooleanExpression booleanExpression) {
        return paymentGroupDetailRepository.insertPaymentsTOPaymentDetails(paymentGroupId, bankId, durate, booleanExpression);
    }
}
