package ir.tamin.finance.payment.rest.dto.systemtype;

import ir.tamin.finance.payment.enums.SystemTypeEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record SystemTypeCreationRequest(@NotNull(message = "system.type.code.not.null") String code,
                                        @NotBlank(message = "system.type.title.not.blank") String title,
                                        @NotBlank(message = "system.type.title.en.not.blank") String titleEn,
                                        @NotNull(message = "system.type.system.type.not.null")
                                        SystemTypeEnum systemType,
                                        String description) {
}
