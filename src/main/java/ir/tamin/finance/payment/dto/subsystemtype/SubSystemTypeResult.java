package ir.tamin.finance.payment.dto.subsystemtype;

public record SubSystemTypeResult(Integer id,
                                  String title,
                                  String titleEn,
                                  String code,
                                  String description,
                                  Integer systemTypeId,
                                  boolean active) {
}