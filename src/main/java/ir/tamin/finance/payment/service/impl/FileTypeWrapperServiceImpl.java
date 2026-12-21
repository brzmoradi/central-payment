package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.file.type.FileTypeResult;
import ir.tamin.finance.payment.enums.FileTypeEnum;
import ir.tamin.finance.payment.service.FileTypeWrapperService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class FileTypeWrapperServiceImpl implements FileTypeWrapperService {

    private final MessageResourceHelper messageResourceHelper;

    @Override
    public FileTypeResult getFileType(FileTypeEnum fileType) {
        return new FileTypeResult(fileType.name(),
                messageResourceHelper.getMessage(fileType.getDeclaringClass().getName() + "." + fileType.name())
        );
    }

    @Override
    public PagedResult<FileTypeResult> getAllControlTypes() {

        List<FileTypeResult> results = Stream.of(FileTypeEnum.values())
                .filter(a -> a.getType().equals(FileTypeEnum.Type.CONTROL))
                .map(this::getFileType)
                .toList();

        return PagedResult.<FileTypeResult>builder().list(results)
                .total(results.size())
                .build();
    }

    @Override
    public PagedResult<FileTypeResult> getAllPaymentTypes() {

        List<FileTypeResult> results = Stream.of(FileTypeEnum.values())
                .filter(a -> a.getType().equals(FileTypeEnum.Type.PAYMENT))
                .map(this::getFileType)
                .toList();

        return PagedResult.<FileTypeResult>builder().list(results)
                .total(results.size())
                .build();
    }
}
