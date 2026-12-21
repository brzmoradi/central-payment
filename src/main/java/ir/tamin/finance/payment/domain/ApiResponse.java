package ir.tamin.finance.payment.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.http.HttpStatus;

import java.io.Serializable;
import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T>(int status, String family, String reason, String traceId, T data,
                             String message) implements Serializable {

    public static <T> ApiResponse<T> of(HttpStatus status, T data, String message) {
        return new ApiResponse<>(status.value(), status.series().name(), status.getReasonPhrase(),
                UUID.randomUUID().toString(), data, message);
    }

    public static <T> ApiResponse<T> of(HttpStatus status, T data) {
        return new ApiResponse<>(status.value(), status.series().name(), status.getReasonPhrase(),
                UUID.randomUUID().toString(), data, null);
    }

    public static <T> ApiResponse<T> of(int statusCode, T data) {
        HttpStatus status = HttpStatus.valueOf(statusCode);
        return new ApiResponse<>(statusCode, status.series().name(), status.getReasonPhrase(),
                UUID.randomUUID().toString(), data, null);
    }

    public static ApiResponse<Void> of(HttpStatus status) {
        return of(status, null, null);
    }

    public static <T> ApiResponse<T> ok(T data) {
        return of(HttpStatus.OK, data, null);
    }

    public static <T> ApiResponse<T> ok(String message) {
        return of(HttpStatus.OK, null, message);
    }

    public static <T> ApiResponse<T> ok() {
        return of(HttpStatus.OK, null, null);
    }

    public static <T> ApiResponse<T> created(T data) {
        return of(HttpStatus.CREATED, data, null);
    }

    public static <T> ApiResponse<T> created(T data, String message) {
        return of(HttpStatus.CREATED, data, message);
    }

}
