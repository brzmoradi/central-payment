package ir.tamin.finance.payment.service.abstraction;

import ir.tamin.finance.payment.dto.file.GeneratedFileDTO;
import ir.tamin.finance.payment.dto.file.QueryPaymentsConditionForCreateFileCommand;
import ir.tamin.finance.payment.enums.BankFileHandleType;
import ir.tamin.finance.payment.enums.FileTypeEnum;

public interface GenerateAndSaveFileAbstractService {

    GeneratedFileDTO generate(Long groupId,
                              BankFileHandleType bankFileType,
                              FileTypeEnum exportFileStrategy);

    GeneratedFileDTO generate( QueryPaymentsConditionForCreateFileCommand command);

}
