package ir.tamin.finance.payment.entity;

import ir.tamin.finance.payment.entity.base.BaseEntity;
import ir.tamin.finance.payment.entity.converter.RejectTypeConverter;
import ir.tamin.finance.payment.entity.converter.RejectedReasonTypeConverter;
import ir.tamin.finance.payment.entity.converter.RejectionStatusConverter;
import ir.tamin.finance.payment.entity.converter.ReturnStageConverter;
import ir.tamin.finance.payment.enums.RejectReasonType;
import ir.tamin.finance.payment.enums.RejectType;
import ir.tamin.finance.payment.enums.RejectionStatus;
import ir.tamin.finance.payment.enums.ReturnStage;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;


@Setter
@Getter
@Entity
@Table(name = RejectedPaymentEntity.TABLE_NAME)
public class RejectedPaymentEntity extends BaseEntity {

    public final static String TABLE_NAME = "TB_REJECTED_PAYMENT";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "payment_id", nullable = false, foreignKey = @ForeignKey(name = "FK_TB_REJECTED_PAYMENT_PAYMENT_ID"))
    private PaymentEntity payment;

    @ManyToOne
    @JoinColumn(name = "payment_group_id", foreignKey = @ForeignKey(name = "FK_TB_REJECTED_PAYMENT_PAYMENT_GROUP_ID"))
    private PaymentGroupEntity paymentGroup;

    @ManyToOne
    @JoinColumn(name = "system_type_id", nullable = false, foreignKey = @ForeignKey(name = "FK_TB_REJECTED_PAYMENT_SYSTEM_TYPE_ID"))
    private SystemTypeEntity systemType;

    @Convert(converter = RejectTypeConverter.class)
    private RejectType rejectType;

    @Column(name = "reject_reason_type")
    @Convert(converter = RejectedReasonTypeConverter.class)
    private RejectReasonType rejectReasonType;

    @Column(name = "reject_reason_title")
    private String rejectReasonTitle;

    private LocalDateTime decidedDate;

    @Convert(converter = RejectionStatusConverter.class)
    private RejectionStatus rejectStatus;

    @Convert(converter = ReturnStageConverter.class)
    private ReturnStage returnStage;

    private String decidedBy;

    private String description;
}
