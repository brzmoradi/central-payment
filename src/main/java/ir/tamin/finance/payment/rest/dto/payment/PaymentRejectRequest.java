package ir.tamin.finance.payment.rest.dto.payment;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class PaymentRejectRequest {
    @NotEmpty(message = "payment.reject.request.reference.id.reason.not.empty")
    @Valid
    private List<PaymentRejectInfo> rejectInfos;

    @Setter
    @Getter
    public static class PaymentRejectInfo {

        @NotBlank(message = "payment.reject.request.reference.id.not.blank")
        private String referenceId;

        @NotBlank(message = "payment.reject.request.system.code.not.blank")
        private String systemCode;

        @NotBlank(message = "payment.reject.request.reason.not.empty")
        private String reason;
    }

}