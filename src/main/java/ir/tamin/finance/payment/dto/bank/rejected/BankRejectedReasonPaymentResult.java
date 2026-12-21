package ir.tamin.finance.payment.dto.bank.rejected;

import ir.tamin.finance.payment.dto.RejectedReasonTypeResult;
import ir.tamin.finance.payment.enums.RejectReasonType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BankRejectedReasonPaymentResult {
    private Long id;
    private RejectReasonType rejectReasonType;
    private RejectedReasonTypeResult rejectReasonTypeResult;
    private Long paymentId;
    private String createdBy;
    private LocalDateTime createdDate;
}
