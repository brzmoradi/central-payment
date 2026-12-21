package ir.tamin.finance.payment.dto.rejectedpayment;

import ir.tamin.finance.payment.enums.RejectType;
import lombok.Data;

@Data
public class RejectedPaymentCountRejectTypeDTO {
    private Long count;
    private RejectType rejectType;
}
