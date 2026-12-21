package ir.tamin.finance.payment.dto.file;

import ir.tamin.finance.payment.enums.FileStatusEnum;
import ir.tamin.finance.payment.enums.FileTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GeneratedFileDTO {
    private byte[] fileContent;
    private String fileName;
    private FileTypeEnum fileType;
    private FileStatusEnum fileStatus;
    private Long count;
    private Long sumAmount;
}
