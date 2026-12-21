package ir.tamin.finance.payment.rest.dto.sign.setting;

import ir.tamin.finance.payment.enums.VerifyType;
import ir.tamin.finance.payment.rest.validator.ValidEnum;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record SignSettingCreateRequest(
        @NotNull(message = "sign.setting.sign.number.not.null")
        @Max(value = 10, message = "sign.setting.sign.number.max")
        @Min(value = 1, message = "sign.setting.sign.number.min")
        Short signNumber,
        @NotNull(message = "sign.setting.system.type.id.not.null")
        Long systemTypeId,
        @NotBlank(message = "sign.setting.sign.substitute.user.not.blank")
        String substituteSignerUser,
        @NotBlank(message = "sign.setting.sign.signer.user.not.blank")
        String signerUser,
        @NotNull(message = "sign.setting.sign.verify.type.not.blank")
        @ValidEnum(enumClass = VerifyType.class, message = "Invalid verify type. Allowed values: {allowedValues}")
        String verifyType
) {
}
