package ir.tamin.finance.payment.dto.payment;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreatedResult {
    private String createdBy;
    private LocalDateTime createdDate;
}
