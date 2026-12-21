package ir.tamin.finance.payment.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Entity
@Table(name = PensionPaymentEntity.TABLE_NAME)
@PrimaryKeyJoinColumn(name = "PAYMENT_ID")
@Inheritance(strategy = InheritanceType.JOINED)
@Data
@EqualsAndHashCode(callSuper = true)
public class PensionPaymentEntity extends PaymentEntity {

    public final static String TABLE_NAME = "TB_PENSION_PAYMENT";

    private Boolean coworker;
    private String pensionerNumber;
    private Long postponePaymentPersianMonthDate;

    private String pensionConfirmUser;
    private LocalDateTime pensionConfirmDate;

    private String financialConfirmUser;
    private LocalDateTime financialConfirmDate;

    private String branchManagerConfirmUser;
    private LocalDateTime branchManagerConfirmDate;
}
