package ir.tamin.finance.payment.entity;

import ir.tamin.finance.payment.entity.base.BaseUpdatedEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = SubSystemTypeEntity.TABLE_NAME, uniqueConstraints = {
        @UniqueConstraint(name = "UK_TB_SUB_SYSTEM_TYPES_CODE", columnNames = {"code"}),
        @UniqueConstraint(name = "UK_TB_SUB_SYSTEM_TYPES_TITLE", columnNames = {"title"}),
        @UniqueConstraint(name = "UK_TB_SUB_SYSTEM_TYPES_TITLE_EN", columnNames = {"titleEn"})
})
public class SubSystemTypeEntity extends BaseUpdatedEntity {

    public final static String TABLE_NAME = "TB_SUB_SYSTEM_TYPES";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String title;
    private String titleEn;
    private String code;
    private String description;
    @Column(name = "is_active")
    private boolean active = true;

    @ManyToOne
    @JoinColumn(name = "system_type_id", nullable = false, foreignKey = @ForeignKey(name = "FK_TB_SUB_SYSTEM_TYPES_SYSTEM_TYPE_ID"))
    private SystemTypeEntity systemType;
}
