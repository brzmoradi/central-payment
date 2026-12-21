package ir.tamin.finance.payment.rest.dto;

import ir.tamin.finance.payment.enums.FileTypeEnum;
import ir.tamin.finance.payment.rest.validator.ValidEnum;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class NationalityPaymentGroupRequest {

    @NotNull(message = "file.type.not.valid")
    @ValidEnum(enumClass = FileTypeEnum.class,
            message = "Invalid file types. Allowed values: {allowedValues}")
    private FileTypeEnum fileType;
}
