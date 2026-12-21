package ir.tamin.finance.payment.service;

import ir.tamin.finance.payment.enums.FileTypeEnum;
import ir.tamin.finance.payment.enums.NationalityEnum;

public interface FileTypeNationalityService {
    NationalityEnum getNationalityFromFileType(FileTypeEnum fileType);
}
