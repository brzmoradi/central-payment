package ir.tamin.finance.payment.service.abstraction;

public interface ApprovePaymentGroupAbstractService {
    void approvePaymentsByPaymentGroupId(long paymentGroupId, String description);
}
