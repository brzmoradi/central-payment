package ir.tamin.finance.payment.dto.payment.cheque;

import java.time.LocalDate;

public record UpdateChequeCommand(LocalDate chequeDate, String chequeNumber, String description) {
}
