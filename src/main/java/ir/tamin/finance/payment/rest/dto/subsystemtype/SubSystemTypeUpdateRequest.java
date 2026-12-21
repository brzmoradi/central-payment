package ir.tamin.finance.payment.rest.dto.subsystemtype;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record SubSystemTypeUpdateRequest(@NotNull(message = "sub.system.type.id.not.null") Integer id,
                                         @NotBlank(message = "sub.system.type.title.not.blank") String title,
                                         @NotBlank(message = "sub.system.type.title.en.not.blank") String titleEn,
                                         @NotNull(message = "sub.system.type.active.not.null") Boolean active,
                                         String description) {

}