package ir.tamin.finance.payment.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

import java.util.UUID;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BaseResponse<T> {

    private final Integer status;
    private final FamilyType family;
    private final String message;
    private final T data;
    private final String traceId;

    public BaseResponse(T data, Integer status, FamilyType family, String message) {
        this.data = data;
        this.status = status;
        this.family = family;
        this.message = message;
        this.traceId = UUID.randomUUID().toString();
    }

    public BaseResponse(Integer status, FamilyType family, String message) {
        this.data = null;
        this.status = status;
        this.family = family;
        this.message = message;
        this.traceId = UUID.randomUUID().toString();
    }

    public BaseResponse(String message, T data) {
        this(data, HttpStatus.OK.value(), FamilyType.SUCCESSFUL, message);
    }

    public BaseResponse(T data) {
        this(null, data);
    }

    public BaseResponse(String message) {
        this(message, null);
    }

    public enum FamilyType {
        SUCCESSFUL,
        ERROR,
        CLIENT_ERROR
    }

}
