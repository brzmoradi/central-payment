package ir.tamin.finance.payment.rest.dto.bank;

import ir.tamin.finance.payment.enums.BankFileHandleType;
import jakarta.validation.constraints.NotNull;

public record UpdateBankFileHandleTypeRequest(@NotNull(message = "bank.file.handle.type.mandatory")
                                              BankFileHandleType bankFileHandleType) {
}
