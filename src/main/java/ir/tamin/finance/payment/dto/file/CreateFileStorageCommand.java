package ir.tamin.finance.payment.dto.file;

import ir.tamin.finance.payment.enums.FileMimeTypeEnum;
import ir.tamin.finance.payment.enums.FileStatusEnum;
import ir.tamin.finance.payment.enums.FileTypeEnum;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class CreateFileStorageCommand {
    private Long paymentGroupId;
    private byte[] fileContent;
    private String fileName;
    private Long recordCount;
    private FileStatusEnum status;
    private FileTypeEnum fileType;
    private FileMimeTypeEnum fileMimeType;
}
