package ir.tamin.finance.payment.dto.bank;

public record BankUpdateCommand(String code,
                                String title,
                                String titleEn) {
}
