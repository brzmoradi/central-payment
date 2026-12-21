package ir.tamin.finance.payment.entity;

import ir.tamin.finance.payment.enums.TransferStrategyEnum;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = BankSystemSettingEntity.TABLE_NAME)
public class BankSystemSettingEntity {

    public final static String TABLE_NAME = "BANK_SYSTEM_SETTING";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Integer bankId;

    @Enumerated(EnumType.STRING)
    private TransferStrategyEnum transferStrategy;

    private boolean defaultStrategy;
}
