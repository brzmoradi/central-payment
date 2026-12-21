package ir.tamin.finance.payment.dto.outbox;

import org.springframework.kafka.support.SendResult;

public record KafkaSendResult(OutBoxReturnPaymentMessageDTO message,
                              SendResult<String, Object> result,
                              Throwable error) {
}
