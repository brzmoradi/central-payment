package ir.tamin.finance.payment.dto.returnpayment;

import ir.tamin.finance.payment.enums.ReturnStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReturnPaymentHeadUpdateStatusCommand {

    private ReturnStatus returnStatus;
    private LocalDateTime processingStartedAt;
    private LocalDateTime processingEndedAt;
    private Long countProcessedDetail;
}
