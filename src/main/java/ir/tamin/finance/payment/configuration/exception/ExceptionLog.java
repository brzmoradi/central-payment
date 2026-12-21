package ir.tamin.finance.payment.configuration.exception;

import ir.tamin.springframework.logging.content.LogContent;
import lombok.Builder;

@Builder
public record ExceptionLog(String message, Object content) implements LogContent {
}
