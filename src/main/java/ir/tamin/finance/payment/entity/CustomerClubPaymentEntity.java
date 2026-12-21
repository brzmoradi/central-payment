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
@Table(name = CustomerClubPaymentEntity.TABLE_NAME)
@PrimaryKeyJoinColumn(name = "PAYMENT_ID")
@Inheritance(strategy = InheritanceType.JOINED)
@Data
@EqualsAndHashCode(callSuper = true)
public class CustomerClubPaymentEntity extends PaymentEntity {

    public final static String TABLE_NAME = "TB_CUSTOMER_CLUB_PAYMENT";

    private String loanNumber;
    private String installmentNumber;
    private Integer applicationType;
    private String storeId;
    private String storeName;
    private String invoiceId;
    private LocalDateTime invoiceDate;
    private Integer invoicePersianDate;

}
