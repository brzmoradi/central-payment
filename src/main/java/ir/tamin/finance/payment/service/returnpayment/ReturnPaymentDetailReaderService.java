package ir.tamin.finance.payment.service.returnpayment;

import ir.tamin.finance.payment.dto.outbox.OutBoxReturnPaymentMessageDTO;

import java.util.List;

public interface ReturnPaymentDetailReaderService {

    List<OutBoxReturnPaymentMessageDTO> readBatch(
            Long headId,
            int batchSize
    );

    void markProcessing(List<Long> ids);

    void markFailed(
            Long detailId,
            Exception exception
    );

    void markSent(List<Long> detailId);

}
