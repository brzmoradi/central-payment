package ir.tamin.finance.payment.rest.dto.sign.setting;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record SystemTypeSignerCreateRequest(
        @NotNull(message = "system.type.signer.system.type.id.not.null")
        Integer systemTypeId,
        @Min(value = 0, message = "system.type.signer.number.of.signer.min.value")
        @NotNull(message = "system.type.signer.number.signers.not.null")
        Integer numberOfSigners) {
}
