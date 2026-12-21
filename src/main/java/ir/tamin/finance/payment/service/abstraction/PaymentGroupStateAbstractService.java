package ir.tamin.finance.payment.service.abstraction;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupStatesResult;

public interface PaymentGroupStateAbstractService {

    PagedResult<PaymentGroupStatesResult> getAllPaymentGroupStates(Long paymentGroupId);

}
