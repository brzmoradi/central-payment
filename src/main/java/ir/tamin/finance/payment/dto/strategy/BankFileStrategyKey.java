package ir.tamin.finance.payment.dto.strategy;

import ir.tamin.finance.payment.enums.BankFileHandleType;
import ir.tamin.finance.payment.enums.FileTypeEnum;

public record BankFileStrategyKey(BankFileHandleType bankFileType, FileTypeEnum exportFileStrategy) {
}
