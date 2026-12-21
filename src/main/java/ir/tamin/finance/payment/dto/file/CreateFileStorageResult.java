package ir.tamin.finance.payment.dto.file;

import ir.tamin.finance.payment.dto.payment.group.PaymentGroupResult;
import ir.tamin.finance.payment.enums.FileMimeTypeEnum;
import ir.tamin.finance.payment.enums.FileStatusEnum;
import ir.tamin.finance.payment.enums.FileTypeEnum;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreateFileStorageResult {
    private Long id;
    private String fileName;
    private FileTypeEnum fileType;
    private String fileTypePersian;
    private FileMimeTypeEnum fileMimeType;
    private Long recordCount;
    private Long fileSizeKiloBytes;
    private FileStatusEnum status;
    private LocalDateTime createdDate;
    private String createdBy;
    private PaymentGroupResult paymentGroup;
}
