package ir.tamin.finance.payment.dto.systemtype;

public record SystemTypeUpdateCommand(Integer id, String title, String titleEn, String description, boolean active) {
}
