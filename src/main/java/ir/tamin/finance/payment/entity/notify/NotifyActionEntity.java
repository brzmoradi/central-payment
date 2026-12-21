package ir.tamin.finance.payment.entity.notify;

import ir.tamin.finance.payment.entity.PaymentGroupEntity;
import ir.tamin.finance.payment.entity.SystemTypeEntity;
import ir.tamin.finance.payment.entity.base.BaseUpdatedEntity;
import ir.tamin.finance.payment.enums.NotifyStatus;
import ir.tamin.finance.payment.enums.NotifyType;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
@Table(name = NotifyActionEntity.TABLE_NAME)
public class NotifyActionEntity extends BaseUpdatedEntity {

    public final static String TABLE_NAME = "TB_NOTIFY_ACTION";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JoinColumn(name = "payment_group_id")
    @ManyToOne(cascade = CascadeType.ALL)
    private PaymentGroupEntity paymentGroup;

    @JoinColumn(name = "system_type_id")
    @ManyToOne(cascade = CascadeType.ALL)
    private SystemTypeEntity systemType;

    @Enumerated(EnumType.STRING)
    private NotifyType notifyType;

    @Enumerated(EnumType.STRING)
    private NotifyStatus notifyStatus;

    private Integer totalMatched;
    private Integer totalSent;
    private Integer totalFailed;
    private Long lastCursorId;
    private String errorMessage;

    private Integer retryCount;

    private LocalDateTime FinishedAt;

}
