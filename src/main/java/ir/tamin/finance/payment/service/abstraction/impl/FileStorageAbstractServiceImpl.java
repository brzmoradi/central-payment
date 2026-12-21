package ir.tamin.finance.payment.service.abstraction.impl;

import ir.tamin.finance.payment.dto.file.CreateFileStorageResult;
import ir.tamin.finance.payment.dto.file.FileContentProjection;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupResult;
import ir.tamin.finance.payment.enums.FileStatusEnum;
import ir.tamin.finance.payment.enums.FileTypeEnum;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.exception.NotFoundException;
import ir.tamin.finance.payment.exception.UnAuthorizedSystemTypeException;
import ir.tamin.finance.payment.mapper.FileStorageMapper;
import ir.tamin.finance.payment.repository.FileStorageRepository;
import ir.tamin.finance.payment.service.PaymentGroupService;
import ir.tamin.finance.payment.service.abstraction.FileStorageAbstractService;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.List;
import java.util.stream.Stream;

@RequiredArgsConstructor
public abstract class FileStorageAbstractServiceImpl implements FileStorageAbstractService {

    private final FileStorageRepository fileStorageRepository;
    private final FileStorageMapper fileStorageMapper;
    private final PaymentGroupService paymentGroupService;


    @Override
    public CreateFileStorageResult get(Long id) {
        CreateFileStorageResult createFileStorageResult = fileStorageRepository.findById(id)
                .map(fileStorageMapper::toResult)
                .orElseThrow(() -> new NotFoundException("file.id.not.found"));
        checkAuthorizePaymentGroup(createFileStorageResult.getPaymentGroup());
        return createFileStorageResult;
    }

    @Transactional
    @Override
    public void deleteById(Long id) {
        var createFileStorageResult = this.get(id);
        fileStorageRepository.deleteById(id);
    }


    @Override
    public List<CreateFileStorageResult> getControlFilesByPaymentGroupId(Long paymentGroupId) {
        checkAndGetPaymentGroup(paymentGroupId);
        List<FileTypeEnum> controlFileTypes = Stream.of(FileTypeEnum.values())
                .filter(a -> a.getType().equals(FileTypeEnum.Type.CONTROL))
                .toList();

        return fileStorageRepository.findByFileTypeInAndPaymentGroup_Id(controlFileTypes, paymentGroupId)
                .stream()
                .map(fileStorageMapper::toResult)
                .toList();
    }

    @Override
    public List<CreateFileStorageResult> getPaymentFilesByPaymentGroupId(Long paymentGroupId) {
        checkAndGetPaymentGroup(paymentGroupId);
        List<FileTypeEnum> controlFileTypes = Stream.of(FileTypeEnum.values())
                .filter(a -> a.getType().equals(FileTypeEnum.Type.PAYMENT))
                .toList();

        return fileStorageRepository.findByFileTypeInAndPaymentGroup_Id(controlFileTypes, paymentGroupId)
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
        checkAndGetPaymentGroup(fileContentProjection.getGroupId());
        if (!fileContentProjection.getStatus().equals(FileStatusEnum.SUCCESS) ||
                fileContentProjection.getContent().length == 0 ||
                fileContentProjection.getFileSizeBytes() == 0) {
            throw new BadRequestException("file.id.not.success");
        }
        return new ByteArrayInputStream(fileContentProjection.getContent());
    }

    private void checkAndGetPaymentGroup(Long paymentGroupId) {
        PaymentGroupResult paymentGroupResult = paymentGroupService.getById(paymentGroupId);
        checkAuthorizePaymentGroup(paymentGroupResult);
    }

    private void checkAuthorizePaymentGroup(PaymentGroupResult paymentGroupResult) {
        if (!paymentGroupResult.getSystem().systemType().equals(getSystemType())) {
            throw new UnAuthorizedSystemTypeException();
        }
    }


    public abstract SystemTypeEnum getSystemType();

}
