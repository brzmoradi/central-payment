package ir.tamin.finance.payment.service.abstraction;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.systemtype.paymentmode.SystemTypePaymentModeResult;

public interface SystemTypePaymentModeAbstractService {

    PagedResult<SystemTypePaymentModeResult> getPaymentModes();

}
