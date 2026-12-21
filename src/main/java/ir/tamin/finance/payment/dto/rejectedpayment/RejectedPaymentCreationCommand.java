package ir.tamin.finance.payment.dto.rejectedpayment;

import ir.tamin.finance.payment.enums.RejectType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class RejectedPaymentCreationCommand {
    private Long paymentId;
    private Long paymentGroupId;
    private Integer systemTypeId;
    private RejectType rejectType;
    private String description;
    private String rejectReasonTypeCode;
    private String rejectReasonTitle;
}
