package ir.tamin.finance.payment.service.impl.returnpayment;

import ir.tamin.finance.payment.dto.outbox.OutBoxReturnPaymentMessageDTO;
import ir.tamin.finance.payment.enums.PublishStatus;
import ir.tamin.finance.payment.repository.ReturnPaymentDetailQueryDslRepository;
import ir.tamin.finance.payment.repository.ReturnPaymentDetailRepository;
import ir.tamin.finance.payment.service.returnpayment.ReturnPaymentDetailReaderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class ReturnPaymentDetailReaderServiceImpl implements ReturnPaymentDetailReaderService {

    private final ReturnPaymentDetailQueryDslRepository detailRepository;

    private final ReturnPaymentDetailRepository returnPaymentDetailRepository;

    @Transactional(readOnly = true)
    @Override
    public List<OutBoxReturnPaymentMessageDTO> readBatch(Long headId, int batchSize) {
        try (Stream<OutBoxReturnPaymentMessageDTO> stream =
                     detailRepository.streamPendingDetails(
                             headId,
                             PublishStatus.PENDING
                     )) {
            return stream
                    .limit(batchSize)
                    .toList();
        }
    }


    @Transactional
    public void markProcessing(List<Long> ids) {
        returnPaymentDetailRepository.markProcessing(
                ids,
                PublishStatus.PENDING,
                PublishStatus.PROCESSING,
                LocalDateTime.now()
        );
    }

    @Transactional
    public void markSent(List<Long> detailIds) {
        returnPaymentDetailRepository.markSent(
                detailIds,
                PublishStatus.SENT,
                LocalDateTime.now()
        );
    }


    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void markFailed(
            Long detailId,
            Exception exception
    ) {

        returnPaymentDetailRepository.markFailed(
                detailId,
                PublishStatus.FAILED,
                truncate(exception.getMessage())
        );
    }


    private String truncate(String value) {

        if (value == null) {
            return null;
        }

        return value.length() <= 400
                ? value
                : value.substring(0, 399);
    }
}
