package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.constant.CacheKeyConstants;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.PaymentStatusWrapperResult;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.service.PaymentStatusWrapperService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class PaymentStatusWrapperServiceImpl implements PaymentStatusWrapperService {

    private final MessageResourceHelper messageResourceHelper;

    @Cacheable(value = CacheKeyConstants.PAYMENT_STATUS_CACHE_NAME , key = "#paymentStatus.name()")
    @Override
    public PaymentStatusWrapperResult get(PaymentStatus paymentStatus) {
        return new PaymentStatusWrapperResult(paymentStatus,
                messageResourceHelper.getMessage(paymentStatus.getDeclaringClass().getName() + "." + paymentStatus.name()));
    }

    @Cacheable(CacheKeyConstants.PAYMENT_STATUS_ALL_CACHE_NAME)
    @Override
    public PagedResult<PaymentStatusWrapperResult> getAll() {
        List<PaymentStatusWrapperResult> result = new LinkedList<>();
        for (PaymentStatus paymentStatus : PaymentStatus.values()) {
            result.add(get(paymentStatus));
        }
        return PagedResult.<PaymentStatusWrapperResult>builder()
                .list(result)
                .total(PaymentStatus.values().length)
                .build();
    }
}
