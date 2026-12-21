package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.file.type.FileTypeResult;
import ir.tamin.finance.payment.enums.FileTypeEnum;

public interface FileTypeWrapperService {

    FileTypeResult getFileType(FileTypeEnum fileType);

    PagedResult<FileTypeResult> getAllControlTypes();

    PagedResult<FileTypeResult> getAllPaymentTypes();
}
