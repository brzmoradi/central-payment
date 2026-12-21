package ir.tamin.finance.payment.entity;

import ir.tamin.finance.payment.entity.base.BaseUpdatedEntity;
import ir.tamin.finance.payment.entity.converter.PaymentResourceConverter;
import ir.tamin.finance.payment.enums.AggregateType;
import ir.tamin.finance.payment.enums.PaymentSourceEnum;
import jakarta.persistence.Convert;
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
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.envers.Audited;
import org.hibernate.envers.NotAudited;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
@Table(name = AggregateAccountSettingEntity.TABLE_NAME)
@AllArgsConstructor
@NoArgsConstructor
public class AggregateAccountSettingEntity extends BaseUpdatedEntity {

    public final static String TABLE_NAME = "TB_AGGREGATE_ACCOUNT_SETTING";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "bank_id")
    @NotNull
    private BankEntity bank;
    @Audited
    private String title;

    @Audited
    private String nationalIdentityNumber;

    @Audited
    private String accountNumber;
    @Audited
    @Enumerated(EnumType.STRING)
    private AggregateType aggregateType;
    @Audited
    private String description;
    @Audited
    @Convert(converter = PaymentResourceConverter.class)
    private PaymentSourceEnum paymentSource;

    @NotAudited
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "system_type_id")
    private SystemTypeEntity systemType;
    @Audited
    private Boolean isActive = Boolean.TRUE;

}
