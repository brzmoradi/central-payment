package ir.tamin.finance.payment.entity;

import ir.tamin.finance.payment.entity.base.BaseEntity;
import ir.tamin.finance.payment.enums.FileMimeTypeEnum;
import ir.tamin.finance.payment.enums.FileStatusEnum;
import ir.tamin.finance.payment.enums.FileTypeEnum;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true, onlyExplicitlyIncluded = true)
@Entity
@Table(name = FileStorageEntity.TABLE_NAME)
public class FileStorageEntity extends BaseEntity {
    public static final String TABLE_NAME = "tb_file_storage";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    private String fileName;

    @Enumerated(EnumType.STRING)
    private FileMimeTypeEnum fileMimeType;
    private Long recordCount;
    private Long fileSizeBytes;
    private String checksum;

    @Enumerated(EnumType.STRING)
    private FileStatusEnum status;

    @Enumerated(EnumType.STRING)
    private FileTypeEnum fileType;

    @Lob
    @Column(name = "file_content", nullable = false, columnDefinition = "BLOB")
    @Basic(fetch = FetchType.LAZY)
    private byte[] fileContent;

    @JoinColumn(name = "payment_group_id")
    @ManyToOne(fetch = FetchType.EAGER)
    private PaymentGroupEntity paymentGroup;
}
