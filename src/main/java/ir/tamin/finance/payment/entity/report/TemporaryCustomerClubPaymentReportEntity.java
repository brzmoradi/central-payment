package ir.tamin.finance.payment.entity.report;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import org.hibernate.annotations.Immutable;

@Data
@Entity
@Immutable
@Table(name = TemporaryCustomerClubPaymentReportEntity.TABLE_NAME)
public class TemporaryCustomerClubPaymentReportEntity {


    public final static String TABLE_NAME = "TB_TEMPORARY_CUSTOMER_CLUB_PAYMENT_REPORT";

    @Id
    @Column(name = "ID")
    private Long id;

    @Column(name = "PAYMENT_ID")
    private Long paymentId;

    @Column(name = "FIRST_NAME")
    private String firstName;

    @Column(name = "LAST_NAME")
    private String lastName;

    @Column(name = "NATIONAL_CODE")
    private String nationalCode;

    @Column(name = "NATIONALITY")
    private String nationality;

    @Column(name = "ALPHABET_CODE")
    private Integer alphabetCode;

    @Column(name = "ALPHABET_LETTER")
    private String alphabetLetter;

    @Column(name = "AMOUNT")
    private Long amount;

    @Column(name = "LAST_STATUS")
    private String lastStatus;

    @Column(name = "SUB_SYSTEM_CODE")
    private String subSystemCode;

    @Column(name = "SUB_SYSTEM_TITLE")
    private String subSystemTitle;

    @Column(name = "APPLICATION_TYPE")
    private String applicationType;

    @Column(name = "STORE_NAME")
    private String storeName;

    @Column(name = "STORE_ID")
    private String storeId;

    @Column(name = "LOAN_NUMBER")
    private String loanNumber;

    @Column(name = "INSTALLMENT_NUMBER")
    private String installmentNumber;

    @Column(name = "INVOICE_PERSIAN_DATE")
    private String invoicePersianDate;

    @Column(name = "INVOICE_ID")
    private String invoiceId;
}
