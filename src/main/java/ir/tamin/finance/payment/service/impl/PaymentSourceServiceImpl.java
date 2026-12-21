package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.constant.CacheKeyConstants;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.PaymentSourceResult;
import ir.tamin.finance.payment.enums.PaymentMode;
import ir.tamin.finance.payment.enums.PaymentSourceEnum;
import ir.tamin.finance.payment.service.PaymentSourceService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentSourceServiceImpl implements
        PaymentSourceService {
    private final MessageResourceHelper messageResourceHelper;

    @Cacheable(CacheKeyConstants.PAYMENT_SOURCE_ALL_CACHE_NAME)
    @Override
    public PagedResult<PaymentSourceResult> getAll() {

        List<PaymentSourceResult> result = new LinkedList<>();

        for (PaymentSourceEnum paymentMode : PaymentSourceEnum.values()) {
            result.add(get(paymentMode));
        }
        return PagedResult.<PaymentSourceResult>builder()
                .total(PaymentMode.values().length)
                .list(result)
                .build();
    }

    @Cacheable(value = CacheKeyConstants.PAYMENT_SOURCE_CACHE_NAME, key = "#paymentSource.name()")
    @Override
    public PaymentSourceResult get(PaymentSourceEnum paymentSource) {
        return new PaymentSourceResult(paymentSource.name(),
                messageResourceHelper.getMessage(paymentSource.getDeclaringClass().getName() + "." + paymentSource.name())
        );
    }
}
