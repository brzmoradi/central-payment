package ir.tamin.finance.payment.entity;

import ir.tamin.finance.payment.entity.base.BaseUpdatedEntity;
import ir.tamin.finance.payment.enums.BankFileHandleType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
@Table(name = BankEntity.TABLE_NAME)
public class BankEntity extends BaseUpdatedEntity {

    public final static String TABLE_NAME = "TB_BANK";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String code;
    private String title;
    private String titleEn;
    private Integer priority;

    private Boolean isActive;

    @Enumerated(EnumType.STRING)
    private BankFileHandleType bankFileHandleType;

}
