package ir.tamin.finance.payment.dto.file;

import ir.tamin.finance.payment.enums.FileTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class QueryPaymentsConditionForCreateFileCommand {

    private Long effectivePersianDate;
    private Integer periodPersianMonthDate;
    private String pensionerNumber;
    private String insuranceNumber;
    private Integer subSystemId;
    private FileTypeEnum fileType;
    private Integer bankId;
    private String nationalCode;
    private String accountNumber;
    private Boolean isCoworker;

}
