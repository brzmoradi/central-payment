package ir.tamin.finance.payment.dto.outbox;

import lombok.Data;

@Data
public class OutBoxReturnPaymentMessageDTO {

    private Long detailId;
    private Long paymentId;
    private String payload;

}
