package ir.tamin.finance.payment.rest.dto.customerclub.rejectpayment;

public record RequestRejectPaymentRequest( String referenceId,
                                           String systemTypeCode,
                                           String description) {
}
