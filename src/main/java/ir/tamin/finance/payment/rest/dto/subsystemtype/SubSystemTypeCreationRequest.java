package ir.tamin.finance.payment.rest.dto.subsystemtype;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record SubSystemTypeCreationRequest(@NotNull(message = "sub.system.type.code.not.null") String code,
                                           @NotBlank(message = "sub.system.type.title.not.blank") String title,
                                           @NotBlank(message = "sub.system.type.title.en.not.blank") String titleEn,
                                           @NotNull(message = "sub.system.type.system.type.id.not.null")
                                           Long systemTypeId,
                                           String description) {
}