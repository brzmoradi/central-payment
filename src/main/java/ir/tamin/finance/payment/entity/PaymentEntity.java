package ir.tamin.finance.payment.entity;

import ir.tamin.finance.payment.entity.base.BaseUpdatedEntity;
import ir.tamin.finance.payment.entity.converter.PaymentResourceConverter;
import ir.tamin.finance.payment.enums.AccountType;
import ir.tamin.finance.payment.enums.PaymentSourceEnum;
import ir.tamin.finance.payment.enums.PaymentStatus;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Table(
        name = PaymentEntity.TABLE_NAME,
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "UK_TB_PAYMENT_REFERENCE_SYSTEM",
                        columnNames = {"reference_id", "system_id"}
                )
        }
)
@SequenceGenerator(
        name = "SQ_PAYMENT_IDENTIFIER_GEN",
        sequenceName = "SQ_PAYMENT_IDENTIFIER",
        allocationSize = 100
)
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Data
@EqualsAndHashCode(callSuper = true)
public class PaymentEntity extends BaseUpdatedEntity {

    public final static String TABLE_NAME = "TB_PAYMENT";

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "payment_id_gen")
    @SequenceGenerator(
            name = "payment_id_gen",
            sequenceName = "SQ_PAYMENT_IDENTIFIER",
            allocationSize = 100
    )
    private Long id;

    @Column(name = "last_status", length = 50)
    @Enumerated(EnumType.STRING)
    private PaymentStatus lastStatus;

    @Column(name = "amount")
    private Long amount;

    @Column(name = "first_name", length = 255)
    private String firstName;

    @Column(name = "last_name", length = 255)
    private String lastName;

    @Column(name = "insurance_number", length = 20)
    private String insuranceNumber;

    @Column(name = "national_code", length = 15)
    private String nationalCode;

    @Column(name = "account_number", length = 100)
    private String accountNumber;

    @Column(name = "account_type", length = 50)
    @Enumerated(EnumType.STRING)
    private AccountType accountType;

    @Column(name = "reference_id", length = 100)
    private String referenceId;

    @Column(name = "reference_doc", length = 255)
    private String referenceDoc;

    @Convert(converter = PaymentResourceConverter.class)
    private PaymentSourceEnum paymentSource;

    @Column(name = "reference_time")
    private LocalDateTime referenceTime;

    @Column(name = "nationality", length = 2)
    private String nationality;

    @Column(name = "calculate_start_persian_date")
    private Long calculateStartPersianDate;

    @Column(name = "calculate_end_persian_date")
    private Long calculateEndPersianDate;

    @Column(name = "effective_persian_date")
    private Long effectivePersianDate;

    @Embedded
    private ReferencedPaymentEntity referencedPayment;

    @Column(name = "alphabet_code")
    private Integer alphabetCode;

    private String accountCode;

    @OneToMany(mappedBy = "payment", cascade = CascadeType.ALL)
    private List<PaymentStatesEntity> paymentStates;

    @Column(name = "PERIOD_PERSIAN_MONTH_DATE")
    private Integer periodPersianMonthDate;

    @OneToOne(fetch = FetchType.LAZY, mappedBy = "payment")
    @JoinColumn(
            name = "payment_id",
            referencedColumnName = "payment_id",
            insertable = false,
            updatable = false,
            foreignKey = @ForeignKey(name = "FK_PAYMENT_DETAIL_GROUP_PAYMENT_ID")
    )
    private PaymentGroupDetailEntity groupDetail;


    // for response log

    @OneToMany(
            mappedBy = "payment",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<ReturnPaymentDetailEntity> returnPaymentDetails = new ArrayList<>();

}
