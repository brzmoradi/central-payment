package ir.tamin.finance.payment.dto.systemtype;

import ir.tamin.finance.payment.enums.SystemTypeEnum;

public record SystemTypeCreationCommand(String code, SystemTypeEnum systemType, String title, String titleEn, String description) {
}
