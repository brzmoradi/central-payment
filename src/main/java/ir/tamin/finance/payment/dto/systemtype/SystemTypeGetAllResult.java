package ir.tamin.finance.payment.dto.systemtype;

import ir.tamin.finance.payment.enums.SystemTypeEnum;

public record SystemTypeGetAllResult(Integer id, String code, String title, String titleEn,
                                     String description, boolean active, SystemTypeEnum systemType) {

}

