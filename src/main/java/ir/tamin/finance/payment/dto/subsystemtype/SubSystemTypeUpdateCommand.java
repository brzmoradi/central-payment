package ir.tamin.finance.payment.dto.subsystemtype;

public record SubSystemTypeUpdateCommand(Integer id, String title, String titleEn, String description, boolean active) {
}
