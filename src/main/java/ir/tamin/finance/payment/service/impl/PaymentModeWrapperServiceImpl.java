package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.constant.CacheKeyConstants;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.PaymentModeResult;
import ir.tamin.finance.payment.enums.PaymentMode;
import ir.tamin.finance.payment.service.PaymentModeWrapperService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentModeWrapperServiceImpl implements PaymentModeWrapperService {

    private final MessageResourceHelper messageResourceHelper;

    @Cacheable(CacheKeyConstants.PAYMENT_MODE_ALL_CACHE_NAME)
    @Override
    public PagedResult<PaymentModeResult> getAll() {

        List<PaymentModeResult> result = new LinkedList<>();

        for (PaymentMode paymentMode : PaymentMode.values()) {
            result.add(get(paymentMode));
        }
        return PagedResult.<PaymentModeResult>builder()
                .total(PaymentMode.values().length)
                .list(result)
                .build();
    }

    @Cacheable(value = CacheKeyConstants.PAYMENT_MODE_CACHE_NAME, key = "#paymentMode.name()")
    @Override
    public PaymentModeResult get(PaymentMode paymentMode) {
        return new PaymentModeResult(paymentMode.name(), messageResourceHelper.getMessage(paymentMode.getDeclaringClass().getName() + "." + paymentMode.name()));
    }
}
