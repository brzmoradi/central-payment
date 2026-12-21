package ir.tamin.finance.payment.service.impl.returnpayment;

import ir.tamin.finance.payment.configuration.property.resolver.KafkaSystemTypeTopicResolver;
import ir.tamin.finance.payment.dto.outbox.KafkaSendResult;
import ir.tamin.finance.payment.dto.outbox.OutBoxReturnPaymentMessageDTO;
import ir.tamin.finance.payment.dto.returnedpayment.ReturnStatusWrapperDTO;
import ir.tamin.finance.payment.dto.returnpayment.ReturnPaymentHeadClaimResult;
import ir.tamin.finance.payment.dto.returnpayment.ReturnPaymentHeadUpdateStatusCommand;
import ir.tamin.finance.payment.service.returnpayment.ReturnPaymentDetailReaderService;
import ir.tamin.finance.payment.service.returnpayment.ReturnPaymentHeadClaimService;
import ir.tamin.finance.payment.service.returnpayment.ReturnPaymentHeadService;
import ir.tamin.finance.payment.service.returnpayment.ReturnPaymentOutboxProcessorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.concurrent.CompletableFuture;

@RequiredArgsConstructor
@Service
@Slf4j
public class ReturnPaymentOutboxProcessorServiceImpl implements ReturnPaymentOutboxProcessorService {

    private final ReturnPaymentHeadClaimService claimService;
    private final ReturnPaymentDetailReaderService detailReaderService;
    private final KafkaSystemTypeTopicResolver kafkaSystemTypeTopicResolver;
    private final ReturnPaymentHeadService returnPaymentHeadService;
    private final KafkaTemplate<String, Object> kafkaJsonTemplate;


    @Value("${return.batch.size:1000}")
    private Integer returnBatchSize;

    @Override
    public void process() {
        ReturnPaymentHeadClaimResult claimResult = claimService.claimReturnPaymentHeadId();
        if (claimResult == null) {
            return;
        }

        String topicName = kafkaSystemTypeTopicResolver.resolve(claimResult.getSystemType().systemType(), claimResult.getReturnType());

        while (true) {

            var outBoxReturnPaymentMessageDTOS = detailReaderService.readBatch(claimResult.getId(), returnBatchSize);

            if (CollectionUtils.isEmpty(outBoxReturnPaymentMessageDTOS)) {
                ReturnStatusWrapperDTO returnStatusWrapper = returnPaymentHeadService.getReturnStatus(claimResult.getId());
                returnPaymentHeadService.update(claimResult.getId(), ReturnPaymentHeadUpdateStatusCommand.builder()
                        .returnStatus(returnStatusWrapper.returnStatus())
                        .countProcessedDetail(returnStatusWrapper.sentCount())
                        .processingEndedAt(LocalDateTime.now())
                        .build());
                return;
            }

            detailReaderService.markProcessing(outBoxReturnPaymentMessageDTOS
                    .stream()
                    .map(OutBoxReturnPaymentMessageDTO::getDetailId)
                    .toList());

            var results = outBoxReturnPaymentMessageDTOS.stream()
                    .map(message -> {
                        try {
                            return kafkaJsonTemplate
                                    .send(topicName, message.getPayload())
                                    .handle((sendResult, throwable) ->
                                            new KafkaSendResult(
                                                    message,
                                                    sendResult,
                                                    throwable
                                            )
                                    );
                        } catch (Exception e) {
                            log.error("Sync error while calling kafka send for detailId: {}", message.getDetailId(), e);
                            return CompletableFuture.completedFuture(
                                    new KafkaSendResult(
                                            message,
                                            null,
                                            e
                                    )
                            );
                        }
                    })
                    .toList();

            var allResults = CompletableFuture
                    .allOf(results.toArray(CompletableFuture[]::new))
                    .thenApply(v ->
                            results.stream()
                                    .map(CompletableFuture::join)
                                    .toList()
                    )
                    .join();

            allResults
                    .stream()
                    .filter(i -> i.error() != null)
                    .toList()
                    .forEach(item -> {
                        log.error("Failed to send message to kafka topic {}. Error: {} , message: {}", topicName, item.error(), item.message().getPayload());
                        detailReaderService.markFailed(item.message().getDetailId(), (Exception) item.error());
                    });

            var successDetails = allResults
                    .stream()
                    .filter(i -> i.error() == null)
                    .map(KafkaSendResult::message).map(OutBoxReturnPaymentMessageDTO::getDetailId)
                    .toList();

            if (!successDetails.isEmpty()) {
                detailReaderService.markSent(successDetails);
            }
        }
    }
}
