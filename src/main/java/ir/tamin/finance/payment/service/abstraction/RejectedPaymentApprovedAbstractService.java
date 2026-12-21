package ir.tamin.finance.payment.service.abstraction;

import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentCountRejectTypeDTO;
import ir.tamin.finance.payment.enums.RejectType;

import java.util.List;

public interface RejectedPaymentApprovedAbstractService {
    void approveInternalSystems(Long paymentGroupId);

    void approveBankRejected(Long paymentGroupId);

    void approveOriginSystems(Long paymentGroupId);

    void approveInternalSystems(Long paymentGroupId, List<Long> rejectedPaymentIds);

    void approveBankRejected(Long paymentGroupId, List<Long> rejectedPaymentIds);

    void approveOriginSystems(Long paymentGroupId, List<Long> rejectedPaymentIds);

    void remove(Long paymentGroupId, List<Long> rejectedPaymentIds);

    RejectedPaymentCountRejectTypeDTO countOfPendingRejectedPayments(Long paymentGroupId, RejectType rejectType);

}
