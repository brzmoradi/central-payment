package ir.tamin.finance.payment.dto.rejectedpayment;

import lombok.Data;

@Data
public class RejectedPaymentQueryWithPaymentGroupDTO {
    private Long rejectedPaymentId;
    private Long paymentId;
}
