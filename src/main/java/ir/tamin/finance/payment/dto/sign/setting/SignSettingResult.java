package ir.tamin.finance.payment.dto.sign.setting;

import ir.tamin.finance.payment.enums.VerifyType;

public record SignSettingResult(Integer id,
                                Short signNumber,
                                String substituteSignerUser,
                                String signerUser,
                                VerifyType verifyType) {
}
