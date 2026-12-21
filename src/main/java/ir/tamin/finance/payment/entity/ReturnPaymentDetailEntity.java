package ir.tamin.finance.payment.entity;

import ir.tamin.finance.payment.entity.converter.PublishStatusConverter;
import ir.tamin.finance.payment.enums.PublishStatus;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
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
import lombok.ToString;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = ReturnPaymentDetailEntity.TABLE_NAME)
public class ReturnPaymentDetailEntity {

    public final static String TABLE_NAME = "TB_RETURN_PAYMENT_DETAIL";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "return_payment_head_id", foreignKey = @ForeignKey(name = "FK_TB_RETURN_PAYMENT_DETAIL_RETURN_PAYMENT_HEAD_ID"))
    private ReturnPaymentHeadEntity returnPaymentHead;

    private String payload;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "payment_id",
            nullable = false,
            foreignKey = @ForeignKey(
                    name = "FK_TB_RETURN_PAYMENT_DETAIL_PAYMENT_ID"
            )
    )
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private PaymentEntity payment;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "system_type_id",
            nullable = false,
            foreignKey = @ForeignKey(
                    name = "FK_TB_RETURN_PAYMENT_DETAIL_SYSTEM_TYPE_ID"
            )
    )
    private SystemTypeEntity systemType;

    @Convert(converter = PublishStatusConverter.class)
    private PublishStatus publishStatus;

    private LocalDateTime processingStartedAt;

    private LocalDateTime createdDate;

    private LocalDateTime sentTime;

    private Integer retryCount;

    private String lastError;

    @Version
    private Integer version;

}
