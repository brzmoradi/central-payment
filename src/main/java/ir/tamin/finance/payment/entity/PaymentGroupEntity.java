package ir.tamin.finance.payment.entity;

import ir.tamin.finance.payment.entity.base.BaseUpdatedEntity;
import ir.tamin.finance.payment.entity.converter.PaymentAggregationConverter;
import ir.tamin.finance.payment.entity.converter.PaymentResourceConverter;
import ir.tamin.finance.payment.enums.AggregateType;
import ir.tamin.finance.payment.enums.PaymentGroupStatus;
import ir.tamin.finance.payment.enums.PaymentMode;
import ir.tamin.finance.payment.enums.PaymentSourceEnum;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@Entity
@Data
@Table(name = PaymentGroupEntity.TABLE_NAME)
@EqualsAndHashCode(callSuper = true)
public class PaymentGroupEntity extends BaseUpdatedEntity {

    public final static String TABLE_NAME = "TB_PAYMENT_GROUP";

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private PaymentGroupStatus lastStatus;
    private String title;
    private String description;
    private LocalDate fromDate;
    private LocalDate toDate;
    private Long paymentCount;
    private Long paymentSum;
    @Enumerated(EnumType.STRING)
    private PaymentMode paymentMode;

    @ManyToOne
    @JoinColumn(name = "system_id")
    private SystemTypeEntity system;

    @ManyToOne
    @JoinColumn(name = "bank_id")
    private BankEntity bank;

    @OneToOne(cascade = CascadeType.ALL , orphanRemoval = true)
    @JoinColumn(name = "cheque_id")
    private ChequeEntity cheque;

    @Convert(converter = PaymentResourceConverter.class)
    private PaymentSourceEnum paymentSource;

    @ManyToOne
    @JoinColumn(name = "aggregate_account_setting_id")
    private AggregateAccountSettingEntity aggregateAccountSetting;

    @Convert(converter = PaymentAggregationConverter.class)
    private AggregateType paymentAggregationType;


 /*   @OneToMany(mappedBy = "paymentGroup", cascade = jakarta.persistence.CascadeType.ALL, orphanRemoval = true)
    private List<PaymentGroupStatesEntity> states;*/

}

