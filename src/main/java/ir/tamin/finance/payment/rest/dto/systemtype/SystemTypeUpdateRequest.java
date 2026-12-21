package ir.tamin.finance.payment.rest.dto.systemtype;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record SystemTypeUpdateRequest(@NotNull(message = "system.type.id.not.null") Integer id,
                                      @NotBlank(message = "system.type.title.not.blank") String title,
                                      @NotBlank(message = "system.type.title.en.not.blank") String titleEn,
                                      @NotNull(message = "system.type.active.not.null") Boolean active,
                                      String description) {
}
