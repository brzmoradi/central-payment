package ir.tamin.finance.payment.entity;

import ir.tamin.finance.payment.entity.base.BaseUpdatedEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@Table(name = SystemTypeSignerEntity.TABLE_NAME, uniqueConstraints = {
        @UniqueConstraint(name = "UK_TB_SYSTEM_TYPE_SIGNER_SYSTEM_TYPE_ID", columnNames = {"system_type_id"})
})
@EqualsAndHashCode(callSuper = true)
public class SystemTypeSignerEntity extends BaseUpdatedEntity {

    public final static String TABLE_NAME = "TB_SYSTEM_TYPE_SIGNER";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "system_type_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "FK_SIGNER_SYSTEM_TYPE_ID")
    )
    private SystemTypeEntity systemType;

    private Integer numberOfSigners;

}
