package ir.tamin.finance.payment.dto.systemtype;

import ir.tamin.finance.payment.enums.SystemTypeEnum;

public record SystemTypeResult(Integer id,
                               String code,
                               String title,
                               String titleEn,
                               String description,
                               SystemTypeEnum systemType,
                               boolean active) {
}
