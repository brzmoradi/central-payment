package ir.tamin.finance.payment.service.abstraction;

public interface PaymentGroupVerifiedSystemService {
    void verifiedSystemPaymentsByPaymentGroupId(long paymentGroupId, String description);
}
