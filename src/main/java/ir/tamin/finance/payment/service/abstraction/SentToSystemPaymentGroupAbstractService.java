package ir.tamin.finance.payment.service.abstraction;

public interface SentToSystemPaymentGroupAbstractService {
    void sentToSystemPaymentsByPaymentGroupId(long paymentGroupId, String description);
}
