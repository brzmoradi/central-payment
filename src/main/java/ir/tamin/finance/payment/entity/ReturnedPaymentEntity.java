package ir.tamin.finance.payment.entity;

import ir.tamin.finance.payment.entity.base.BaseEntity;
import ir.tamin.finance.payment.enums.PublishStatus;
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
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = ReturnedPaymentEntity.TABLE_NAME)
public class ReturnedPaymentEntity extends BaseEntity {
    public final static String TABLE_NAME = "TB_RETURNED_PAYMENT";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "payment_id", nullable = false, foreignKey = @ForeignKey(name = "FK_TB_RETURNED_PAYMENTS_PAYMENT_ID"))
    private PaymentEntity payment;

    @ManyToOne
    @JoinColumn(name = "payment_group_id", foreignKey = @ForeignKey(name = "FK_TB_RETURNED_PAYMENTS_PAYMENT_GROUP_ID"))
    private PaymentGroupDetailEntity paymentGroupDetail;

    @Enumerated(EnumType.STRING)
    private ReturnType returnType;

    @Enumerated(EnumType.STRING)
    private PublishStatus publishStatus;

    private String description;
}
