package ir.tamin.finance.payment.rest.dto.bank;

import ir.tamin.finance.payment.enums.FileTypeEnum;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class QueryPaymentsConditionForCreateFileRequest {

    private Long effectivePersianDate;
    private Integer periodPersianMonthDate;
    private String pensionerNumber;
    private String insuranceNumber;
    private Integer subSystemId;
    @NotNull(message = "file.type.is.not.valid")
    private FileTypeEnum fileType;
    @NotNull(message = "bank.id.not.be.empty")
    private Integer bankId;
    private String nationalCode;
    private String accountNumber;
    private Boolean isCoworker;

}
