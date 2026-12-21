package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.dto.outbox.OutBoxReturnPaymentMessageDTO;
import ir.tamin.finance.payment.dto.returnedpayment.ReturnPaymentDetailStatusDTO;
import ir.tamin.finance.payment.enums.PublishStatus;
import ir.tamin.finance.payment.enums.RejectType;
import ir.tamin.finance.payment.enums.RejectionStatus;

import java.util.List;
import java.util.stream.Stream;

public interface ReturnPaymentDetailQueryDslRepository {

    int insertReturnPaymentDetailRejected(List<Long> rejectedPaymentIds, RejectionStatus rejectStatus, Long returnPaymentHeadId, Integer systemTypeId);

    int insertReturnPaymentDetailRejected(Long returnPaymentHeadId,
                                          Integer systemTypeId,
                                          Long paymentGroupId,
                                          RejectionStatus rejectStatus,
                                          RejectType rejectType);

    int insertReturnPaymentDetailRejected(Long returnPaymentHeadId,
                                          Integer systemTypeId,
                                          Long paymentGroupId,
                                          List<Long> rejectedPaymentIds);


    int insertReturnPaymentDetailGlVerified(Long paymentGroupId, Long returnPaymentHeadId, Integer systemTypeId);


    Stream<OutBoxReturnPaymentMessageDTO> streamPendingDetails(
            Long headId,
            PublishStatus status
    );


    List<ReturnPaymentDetailStatusDTO> getDetailStatus(Long returnPaymentHeadId);

}
