package ir.tamin.finance.payment.service.abstraction.impl;

import ir.tamin.finance.payment.dto.file.CreateFileStorageCommand;
import ir.tamin.finance.payment.dto.file.CreateFileStorageResult;
import ir.tamin.finance.payment.dto.file.GeneratedFileDTO;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupResult;
import ir.tamin.finance.payment.enums.FileMimeTypeEnum;
import ir.tamin.finance.payment.enums.FileStatusEnum;
import ir.tamin.finance.payment.enums.FileTypeEnum;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.exception.UnAuthorizedSystemTypeException;
import ir.tamin.finance.payment.service.FileStorageService;
import ir.tamin.finance.payment.service.abstraction.GenerateAndSaveFileAbstractService;
import ir.tamin.finance.payment.service.abstraction.PaymentGroupExportAbstractService;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
public abstract class PaymentGroupExportAbstractServiceImpl implements PaymentGroupExportAbstractService {

    private final GenerateAndSaveFileAbstractService generateAndSaveFileAbstractService;
    private final FileStorageService fileStorageService;


    @Transactional
    @Override
    public void exportAllSupportedFiles(PaymentGroupResult paymentGroup, FileTypeEnum fileTypeEnum) {
        this.validateExistFile(paymentGroup.getId(), fileTypeEnum);
        if (!paymentGroup.getSystem().systemType().equals(getSystemType())) {
            throw new UnAuthorizedSystemTypeException();
        }
        GeneratedFileDTO generatedFileDTO = generateAndSaveFileAbstractService.generate(paymentGroup.getId(), paymentGroup.getBank().bankFileHandleType(), fileTypeEnum);
        fileStorageService.createFile(CreateFileStorageCommand.builder()
                .paymentGroupId(paymentGroup.getId())
                .fileContent(generatedFileDTO.getFileContent())
                .status(generatedFileDTO.getFileStatus())
                .recordCount(generatedFileDTO.getCount())
                .fileType(generatedFileDTO.getFileType())
                .fileMimeType(FileMimeTypeEnum.ZIP)
                .fileName(generatedFileDTO.getFileName())
                .build());
    }


    private void validateExistFile(Long groupId, FileTypeEnum fileTypeEnum) {
        CreateFileStorageResult fileStorageResult = fileStorageService.getByPaymentGroupIdAndFileType(groupId, fileTypeEnum);
        if (fileStorageResult != null) {
            if (fileStorageResult.getStatus().equals(FileStatusEnum.PROCESSING)) {
                throw new BadRequestException("file.status.processing");
            }
            if (fileStorageResult.getStatus().equals(FileStatusEnum.SUCCESS)) {
                throw new BadRequestException("file.status.is.success");
            }
        }
    }

    public abstract SystemTypeEnum getSystemType();

}
