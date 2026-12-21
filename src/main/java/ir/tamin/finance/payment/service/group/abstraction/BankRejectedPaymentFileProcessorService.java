package ir.tamin.finance.payment.service.group.abstraction;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.PaymentResult;
import ir.tamin.finance.payment.entity.PaymentEntity;

import java.io.InputStream;

public interface BankRejectedPaymentFileProcessorService<E extends PaymentEntity, R extends PaymentResult> {
    PagedResult<R> getListByRejectedExelFile(
            Long paymentGroupId,
            InputStream inputStream
    );
}
