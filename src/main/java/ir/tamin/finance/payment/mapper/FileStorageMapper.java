package ir.tamin.finance.payment.mapper;

import ir.tamin.finance.payment.dto.file.CreateFileStorageCommand;
import ir.tamin.finance.payment.dto.file.CreateFileStorageResult;
import ir.tamin.finance.payment.dto.file.type.FileTypeResult;
import ir.tamin.finance.payment.entity.FileStorageEntity;
import ir.tamin.finance.payment.enums.FileTypeEnum;
import ir.tamin.finance.payment.service.FileTypeWrapperService;
import ir.tamin.finance.payment.util.FileSizeUtils;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring")
public abstract class FileStorageMapper {
    @Autowired
    private FileTypeWrapperService fileTypeWrapperService;

    @Mapping(target = "paymentGroup.id", source = "paymentGroupId")
   public abstract FileStorageEntity toEntity(CreateFileStorageCommand createFileStorageCommand);

    @Mapping(target = "fileSizeKiloBytes", source = "fileSizeBytes", qualifiedByName = "toKilobytes")
    @Mapping(target = "fileTypePersian", source = "fileType", qualifiedByName = "toFileTypePersian")
    public abstract CreateFileStorageResult toResult(FileStorageEntity fileStorageEntity);


//    @Mapping(target = "", ignore = true )
//    CreateFileStorageResult toResultList(FileStorageEntity fileStorageEntity);

    @Named("toKilobytes")
    public Long toKilobytes(Long bytes) {
        return FileSizeUtils.bytesToKilobytes(bytes);
    }

    @Named("toFileTypePersian")
    public String toFileTypePersian(FileTypeEnum fileType) {
        FileTypeResult fileTypeResult = fileTypeWrapperService.getFileType(fileType);
        if (fileTypeResult == null)
            return null;
        return fileTypeResult.title();
    }

}
