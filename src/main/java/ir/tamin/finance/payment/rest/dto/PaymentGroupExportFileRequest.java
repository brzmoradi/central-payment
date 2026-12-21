package ir.tamin.finance.payment.rest.dto;

import ir.tamin.finance.payment.enums.FileTypeEnum;
import lombok.Data;

@Data
public class PaymentGroupExportFileRequest {
    private FileTypeEnum exportFileStrategy;
}
