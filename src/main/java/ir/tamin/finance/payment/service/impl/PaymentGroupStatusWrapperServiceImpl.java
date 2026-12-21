package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.constant.CacheKeyConstants;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.PaymentGroupStatusWrapperResult;
import ir.tamin.finance.payment.enums.PaymentGroupStatus;
import ir.tamin.finance.payment.enums.PaymentStatus;
import ir.tamin.finance.payment.service.PaymentGroupStatusWrapperService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class PaymentGroupStatusWrapperServiceImpl implements PaymentGroupStatusWrapperService {

    private final MessageResourceHelper messageResourceHelper;

    @Cacheable(value = CacheKeyConstants.PAYMENT_GROUP_STATUS_CACHE_NAME, key = "#paymentGroupStatus.name()")
    @Override
    public PaymentGroupStatusWrapperResult get(PaymentGroupStatus paymentGroupStatus) {
        return new PaymentGroupStatusWrapperResult(paymentGroupStatus,
                messageResourceHelper.getMessage(paymentGroupStatus.getDeclaringClass().getName() + "." + paymentGroupStatus.name()));
    }

    @Cacheable(value = CacheKeyConstants.PAYMENT_GROUP_STATUS_ALL_CACHE_NAME)
    @Override
    public PagedResult<PaymentGroupStatusWrapperResult> getAll() {
        List<PaymentGroupStatusWrapperResult> result = new LinkedList<>();
        for (PaymentGroupStatus paymentStatus : PaymentGroupStatus.values()) {
            result.add(get(paymentStatus));
        }
        return PagedResult.<PaymentGroupStatusWrapperResult>builder()
                .list(result)
                .total(PaymentStatus.values().length)
                .build();
    }
}
