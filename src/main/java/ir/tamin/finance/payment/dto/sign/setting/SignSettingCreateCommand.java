package ir.tamin.finance.payment.dto.sign.setting;

import ir.tamin.finance.payment.enums.VerifyType;

public record SignSettingCreateCommand(
        Short signNumber,
        String substituteSignerUser,
        String signerUser,
        VerifyType verifyType,
        Integer systemTypeId
) {
}
