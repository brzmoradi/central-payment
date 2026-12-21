package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.dto.file.CreateFileStorageCommand;
import ir.tamin.finance.payment.dto.file.CreateFileStorageResult;
import ir.tamin.finance.payment.dto.file.FileContentProjection;
import ir.tamin.finance.payment.entity.FileStorageEntity;
import ir.tamin.finance.payment.enums.FileStatusEnum;
import ir.tamin.finance.payment.enums.FileTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.exception.NotFoundException;
import ir.tamin.finance.payment.mapper.FileStorageMapper;
import ir.tamin.finance.payment.repository.FileStorageRepository;
import ir.tamin.finance.payment.service.FileStorageService;
import ir.tamin.finance.payment.util.ChecksumUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.List;
import java.util.stream.Stream;

@RequiredArgsConstructor
@Service
public class FileStorageServiceImpl implements FileStorageService {
    @Override
    public CreateFileStorageResult getByPaymentGroupIdAndFileType(Long groupId, FileTypeEnum fileType) {
        FileStorageEntity byPaymentGroupIdAndExportFileType = fileStorageRepository.findByPaymentGroup_IdAndFileType(groupId, fileType);
        return fileStorageMapper.toResult(byPaymentGroupIdAndExportFileType);
    }

    private final FileStorageRepository fileStorageRepository;
    private final FileStorageMapper fileStorageMapper;

    @Override
    public CreateFileStorageResult createFile(CreateFileStorageCommand createFileStorageCommand) {
        FileStorageEntity entity = fileStorageMapper.toEntity(createFileStorageCommand);
        entity.setChecksum(ChecksumUtil.calculateChecksum(createFileStorageCommand.getFileContent()));
        entity.setFileSizeBytes(createFileStorageCommand.getFileContent() != null ? (long) createFileStorageCommand.getFileContent().length : 0L);
        FileStorageEntity fileStorageEntity = fileStorageRepository.save(entity);
        return fileStorageMapper.toResult(fileStorageEntity);
    }

    @Override
    public CreateFileStorageResult get(Long id) {
        return fileStorageRepository.findById(id)
                .map(fileStorageMapper::toResult)
                .orElseThrow(() -> new NotFoundException("file not found"));
    }

    @Transactional
    @Override
    public void deleteById(Long id) {
        var createFileStorageResult = this.get(id);
        fileStorageRepository.deleteById(id);
    }


    @Override
    public List<CreateFileStorageResult> getControlFilesByPaymentGroupId(Long paymentGroupId) {
        List<FileTypeEnum> controlFileTypes = Stream.of(FileTypeEnum.values())
                .filter(a -> a.getType().equals(FileTypeEnum.Type.CONTROL))
                .toList();

        return fileStorageRepository.findByFileTypeInAndPaymentGroup_Id(controlFileTypes , paymentGroupId)
                .stream()
                .map(fileStorageMapper::toResult)
                .toList();
    }

    @Override
    public List<CreateFileStorageResult> getPaymentFilesByPaymentGroupId(Long paymentGroupId) {
        List<FileTypeEnum> controlFileTypes = Stream.of(FileTypeEnum.values())
                .filter(a -> a.getType().equals(FileTypeEnum.Type.PAYMENT))
                .toList();

        return fileStorageRepository.findByFileTypeInAndPaymentGroup_Id(controlFileTypes , paymentGroupId)
                .stream()
                .map(fileStorageMapper::toResult)
                .toList();
    }

    @Transactional(readOnly = true)
    @Override
    public InputStream getFileStream(Long id) {
        FileContentProjection fileContentProjection = fileStorageRepository.findContentById(id);
        if (fileContentProjection == null) {
            throw new NotFoundException("file.id.not.found");
        }
        if (!fileContentProjection.getStatus().equals(FileStatusEnum.SUCCESS) ||
                fileContentProjection.getContent().length == 0 ||
                fileContentProjection.getFileSizeBytes() == 0) {
            throw new BadRequestException("file.id.not.success");
        }
        return new ByteArrayInputStream(fileContentProjection.getContent());
    }
}
