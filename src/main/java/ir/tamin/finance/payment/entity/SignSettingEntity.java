package ir.tamin.finance.payment.entity;

import ir.tamin.finance.payment.entity.base.BaseUpdatedEntity;
import ir.tamin.finance.payment.enums.VerifyType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
@Table(name = SignSettingEntity.TABLE_NAME)
public class SignSettingEntity extends BaseUpdatedEntity {

    public final static String TABLE_NAME = "TB_SIGN_SETTING";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "system_type_id", nullable = false)
    private SystemTypeEntity systemType;

    private Short signNumber;

    private String substituteSignerUser;

    private String signerUser;

    @Enumerated(EnumType.STRING)
    private VerifyType verifyType;
}
