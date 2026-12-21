package ir.tamin.finance.payment.dto.returnpayment;

import ir.tamin.finance.payment.enums.ReturnStatus;
import ir.tamin.finance.payment.enums.ReturnType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReturnPaymentHeadResult {
    private Long id;
    private ReturnType returnType;
    private ReturnStatus returnStatus;
    private Long countDetail;
    private Long countProcessedDetail;
}
