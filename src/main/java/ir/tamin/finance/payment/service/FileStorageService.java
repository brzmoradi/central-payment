package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.dto.file.CreateFileStorageCommand;
import ir.tamin.finance.payment.dto.file.CreateFileStorageResult;
import ir.tamin.finance.payment.enums.FileTypeEnum;

import java.io.InputStream;
import java.util.List;

public interface FileStorageService {
    CreateFileStorageResult createFile(CreateFileStorageCommand createFileStorageCommand);

    CreateFileStorageResult get(Long id);

    void deleteById(Long id);

    CreateFileStorageResult getByPaymentGroupIdAndFileType(Long groupId, FileTypeEnum fileType);

    List<CreateFileStorageResult> getControlFilesByPaymentGroupId(Long paymentGroupId);

    List<CreateFileStorageResult> getPaymentFilesByPaymentGroupId(Long paymentGroupId);

    InputStream getFileStream(Long id);
}
