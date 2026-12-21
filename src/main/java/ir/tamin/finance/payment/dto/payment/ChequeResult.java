package ir.tamin.finance.payment.dto.payment;

import java.time.LocalDate;

public record ChequeResult(Long id,
                           String chequeNumber,
                           Long chequeAmount,
                           LocalDate chequeDate,
                           String description) {
}
