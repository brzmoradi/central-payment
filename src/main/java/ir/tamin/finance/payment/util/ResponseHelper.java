package ir.tamin.finance.payment.util;

import ir.tamin.finance.payment.domain.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ResponseHelper {
    
    public static <T> ResponseEntity<ApiResponse<T>> ok(T entity) {
        return ResponseEntity.ok(ApiResponse.ok(entity));
    }
    
    public static <T> ResponseEntity<ApiResponse<T>> ok() {
        return ResponseEntity.ok(ApiResponse.ok(null));
    }
    
    public static <T> ResponseEntity<ApiResponse<T>> created(T entity) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.created(entity));
    }
    
    public static <T> ResponseEntity<ApiResponse<T>> serverError(T entity) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ApiResponse.of(HttpStatus.INTERNAL_SERVER_ERROR, entity));
    }
    
    public static <T> ResponseEntity<ApiResponse<T>> noContent() {
        return ResponseEntity.noContent().build();
    }
    
    public static <T> ResponseEntity<ApiResponse<T>> of(HttpStatus status, T data) {
        return ResponseEntity.status(status).body(ApiResponse.of(status, data));
    }
    
    public static <T> ResponseEntity<ApiResponse<T>> of(int statusCode, T data) {
        HttpStatus status = HttpStatus.valueOf(statusCode);
        return ResponseEntity.status(status).body(ApiResponse.of(statusCode, data));
    }
}

