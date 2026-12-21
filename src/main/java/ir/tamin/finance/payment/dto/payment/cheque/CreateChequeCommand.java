package ir.tamin.finance.payment.dto.payment.cheque;

import java.time.LocalDate;

public record CreateChequeCommand(LocalDate chequeDate, String chequeNumber, String description) {
}
