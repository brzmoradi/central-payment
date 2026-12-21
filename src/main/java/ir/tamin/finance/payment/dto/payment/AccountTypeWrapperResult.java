package ir.tamin.finance.payment.dto.payment;

import ir.tamin.finance.payment.enums.AccountType;

public record AccountTypeWrapperResult(AccountType code, String title) {
}
