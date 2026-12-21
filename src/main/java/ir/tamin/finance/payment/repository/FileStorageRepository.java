package ir.tamin.finance.payment.repository;

import ir.tamin.finance.payment.dto.file.FileContentProjection;
import ir.tamin.finance.payment.entity.FileStorageEntity;
import ir.tamin.finance.payment.enums.FileTypeEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FileStorageRepository extends JpaRepository<FileStorageEntity, Long> {

    List<FileStorageEntity> findByFileTypeInAndPaymentGroup_Id(List<FileTypeEnum> fileTypeEnum, Long paymentGroupId);

    @Query("SELECT f.status AS status, f.fileSizeBytes AS fileSizeBytes, f.fileContent AS content , f.paymentGroup.id as groupId " +
            "FROM FileStorageEntity f WHERE f.id = :id")
    FileContentProjection findContentById(@Param("id") Long id);


    FileStorageEntity findByPaymentGroup_IdAndFileType(Long paymentGroupId, FileTypeEnum fileTypeEnum);

}
