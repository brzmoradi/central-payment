package ir.tamin.finance.payment.dto.subsystemtype;

public record SubSystemTypeGetAllResult(Integer id,
                                        String code,
                                        String title,
                                        String titleEn,
                                        String description,
                                        Integer systemTypeId,
                                        boolean active) {

}
