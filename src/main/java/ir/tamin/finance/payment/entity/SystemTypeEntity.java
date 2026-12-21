package ir.tamin.finance.payment.entity;

import ir.tamin.finance.payment.entity.base.BaseUpdatedEntity;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

import static ir.tamin.finance.payment.entity.SystemTypeEntity.TABLE_NAME;

@Entity
@Getter
@Setter
@Table(name = TABLE_NAME, uniqueConstraints = {
        @UniqueConstraint(name = "UK_TB_SYSTEM_TYPES_CODE", columnNames = {"code"}),
        @UniqueConstraint(name = "UK_TB_SYSTEM_TYPES_TITLE", columnNames = {"title"}),
        @UniqueConstraint(name = "UK_TB_SYSTEM_TYPES_TITLE_EN", columnNames = {"title_en"})
}, indexes = {
        @Index(name = "IDX_TB_SYSTEM_TYPES_ACTIVE", columnList = "active")
})
public class SystemTypeEntity extends BaseUpdatedEntity {

    public final static String TABLE_NAME = "TB_SYSTEM_TYPES";

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Integer id;
    private String code;
    private String title;
    private String titleEn;
    private String description;
    @Column(name = "is_active")
    private boolean active = true;

    @Enumerated(EnumType.STRING)
    private SystemTypeEnum systemType;

}