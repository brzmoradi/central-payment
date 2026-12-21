package ir.tamin.finance.payment.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = RefundPaymentEntity.TABLE_NAME)
@PrimaryKeyJoinColumn(name = "PAYMENT_ID")
@Inheritance(strategy = InheritanceType.JOINED)
@Setter
@Getter
public class RefundPaymentEntity extends PaymentEntity {

    public final static String TABLE_NAME = "TB_REFUND_PAYMENT";

    private String refundType;
    private String ssn;
}
