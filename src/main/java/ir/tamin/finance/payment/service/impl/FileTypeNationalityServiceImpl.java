package ir.tamin.finance.payment.service.impl;

import ir.tamin.finance.payment.enums.FileTypeEnum;
import ir.tamin.finance.payment.enums.NationalityEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.service.FileTypeNationalityService;
import org.springframework.stereotype.Service;

@Service
public class FileTypeNationalityServiceImpl implements FileTypeNationalityService {
    @Override
    public NationalityEnum getNationalityFromFileType(FileTypeEnum fileType) {
        if (fileType == null) {
            throw new BadRequestException("file.type.not.valid");
        }
        if (fileType.equals(FileTypeEnum.PAYMENT_FILE)) {
            throw new BadRequestException("file.type.nationality.not.valid");
        }
        return switch (fileType) {
            case PAYMENT_FILE -> throw new BadRequestException("file.type.nationality.not.valid");
            case CONTROL_IRANIAN_FILE -> NationalityEnum.IRANIAN;
            case CONTROL_NON_IRANIAN_FILE -> NationalityEnum.FOREIGN;
            default -> throw new BadRequestException("file.type.not.valid");
        };
    }
}
