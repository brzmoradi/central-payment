package ir.tamin.finance.payment.mapper.abstraction;

import ir.tamin.finance.payment.dto.RejectPhaseResult;
import ir.tamin.finance.payment.dto.RejectionStatusResult;
import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentDTO;
import ir.tamin.finance.payment.dto.rejectedpayment.RejectedPaymentResult;
import ir.tamin.finance.payment.enums.PaymentGroupStatus;
import ir.tamin.finance.payment.enums.RejectionStatus;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import org.mapstruct.Mapping;

public interface RejectedPaymentMapper<D extends RejectedPaymentDTO, R extends RejectedPaymentResult> {

    @Mapping(target = "paymentGroupStatusChequePhase", source = "paymentGroupStatus")
    R map(D dto);

    SystemTypeEnum getSystemType();

    default RejectPhaseResult mapRejectedPaymentResult(PaymentGroupStatus paymentGroupStatus) {
        if (paymentGroupStatus == null) {
            return null;
        }
        return new RejectPhaseResult(paymentGroupStatus.getReturnStage().name(), paymentGroupStatus.getReturnStage().getTitle());
    }

    default RejectionStatusResult mapRejectedStatusResult(RejectionStatus rejectionStatus) {
        if (rejectionStatus == null) {
            return null;
        }
        return new RejectionStatusResult(rejectionStatus.name(), rejectionStatus.getTitle());
    }

}
