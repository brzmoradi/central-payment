package ir.tamin.finance.payment.entity;

import ir.tamin.finance.payment.entity.base.BaseEntity;
import ir.tamin.finance.payment.enums.ReturnStatus;
import ir.tamin.finance.payment.enums.ReturnType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = ReturnPaymentHeadEntity.TABLE_NAME)
public class ReturnPaymentHeadEntity extends BaseEntity {

    public final static String TABLE_NAME = "TB_RETURN_PAYMENT_HEAD";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private ReturnType returnType;

    @ManyToOne
    @JoinColumn(name = "system_type_id", foreignKey = @ForeignKey(name = "FK_TB_RETURN_PAYMENT_SYSTEM_TYPE_ID"))
    private SystemTypeEntity systemType;

    @Enumerated(EnumType.STRING)
    private ReturnStatus returnStatus;

    @ManyToOne
    @JoinColumn(name = "payment_group_id", foreignKey = @ForeignKey(name = "FK_TB_RETURN_PAYMENT_PAYMENT_GROUP_ID"))
    private PaymentGroupEntity paymentGroup;

    private LocalDateTime processingStartedAt;

    private LocalDateTime processingEndedAt;

    @Version
    private Integer version;

    private Long countDetail;

    private Long countProcessedDetail;
}
