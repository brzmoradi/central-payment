package ir.tamin.finance.payment.dto.returnpayment;

import ir.tamin.finance.payment.dto.systemtype.SystemTypeResult;
import ir.tamin.finance.payment.enums.ReturnStatus;
import ir.tamin.finance.payment.enums.ReturnType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReturnPaymentHeadClaimResult {
    private Long id;
    private ReturnType returnType;
    private ReturnStatus returnStatus;
    private LocalDateTime processingStartedAt;
    private SystemTypeResult systemType;
    private Integer version;
    private Long countDetail;
    private Long countProcessedDetail;
}
