package ir.tamin.finance.payment.dto.payment;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class BasePaymentCalculationDTO {
    private final Long count;
    private final Long sum;
}
