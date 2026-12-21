package ir.tamin.finance.payment.rest.dto.sign.setting;

import ir.tamin.finance.payment.enums.VerifyType;
import ir.tamin.finance.payment.rest.validator.ValidEnum;
import jakarta.validation.constraints.Size;

public record SignSettingUpdateRequest(
        @Size(max = 10, message = "user.input.max.value")
        String substituteSignerUser,
        @Size(max = 10, message = "user.input.max.value")
        String signerUser,
        @ValidEnum(enumClass = VerifyType.class, message = "Invalid verify type. Allowed values: {allowedValues}")
        String verifyType
) {
}
