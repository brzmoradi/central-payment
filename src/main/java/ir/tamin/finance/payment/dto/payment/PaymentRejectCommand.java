package ir.tamin.finance.payment.dto.payment;

import ir.tamin.finance.payment.enums.RejectType;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class PaymentRejectCommand {
    private List<PaymentRejectInfo> rejectInfos;
    private RejectType rejectType;

    @Setter
    @Getter
    public static class PaymentRejectInfo {
        private String referenceId;
        private String systemCode;
        private String reason;
    }

}
