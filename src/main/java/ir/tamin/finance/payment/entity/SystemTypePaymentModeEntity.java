package ir.tamin.finance.payment.entity;

import ir.tamin.finance.payment.entity.base.BaseUpdatedEntity;
import ir.tamin.finance.payment.enums.PaymentMode;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
@Table(name = SystemTypePaymentModeEntity.TABLE_NAME)
public class SystemTypePaymentModeEntity extends BaseUpdatedEntity {

    public final static String TABLE_NAME = "TB_SYSTEM_TYPE_PAYMENT_MODE";

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Integer id;

    @OneToOne
    @JoinColumn(name = "system_type_id")
    private SystemTypeEntity systemType;

    @Enumerated(EnumType.STRING)
    private PaymentMode paymentMode;

    private Boolean isActive = true;
}
