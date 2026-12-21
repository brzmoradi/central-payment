package ir.tamin.finance.payment.dto.bank;

import ir.tamin.finance.payment.dto.bank.file.BankFileHandleTypeResult;
import ir.tamin.finance.payment.enums.BankFileHandleType;

public record BankResult(Integer id,
                         String code,
                         String title,
                         String titleEn,
                         BankFileHandleType bankFileHandleType,
                         BankFileHandleTypeResult bankFileHandleTypeResult
) {
}
