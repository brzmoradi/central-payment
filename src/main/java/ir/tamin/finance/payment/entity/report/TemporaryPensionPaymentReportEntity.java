package ir.tamin.finance.payment.entity.report;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Immutable;

import java.time.LocalDateTime;

@Entity
@Immutable
@Data
@Table(name = TemporaryPensionPaymentReportEntity.TABLE_NAME)
public class TemporaryPensionPaymentReportEntity {

    public final static String TABLE_NAME = "TB_TEMPORARY_PENSION_PAYMENT_REPORT";

    @Id
    @Column(name = "id")
    private Long id;

    @Column(name = "payment_id")
    private Long paymentId;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "national_code", length = 15)
    private String nationalCode;

    @Column(name = "nationality", length = 100)
    private String nationality;

    @Column(name = "alphabet_code")
    private Integer alphabetCode;

    @Column(name = "last_status")
    private String lastStatus;

    @Column(name = "alphabet_letter", length = 1)
    private String alphabetLetter;

    @Column(name = "amount")
    private Long amount;

    @Column(name = "sub_system_code", length = 8)
    private String subSystemCode;

    @Column(name = "sub_system_title", length = 100)
    private String subSystemTitle;

    @Column(name = "coworker")
    private String coworker;

    @Column(name = "pensioner_number", length = 12)
    private String pensionerNumber;

    @Column(name = "bank_title", length = 100)
    private String bankTitle;

    @Column(name = "bank_code", length = 50)
    private String bankCode;

    @Column(name = "branch_title", length = 100)
    private String branchTitle;

    @Column(name = "branch_code", length = 10)
    private String branchCode;

    @Column(name = "city_name", length = 100)
    private String cityName;

    @Column(name = "city_code", length = 10)
    private String cityCode;

    @Column(name = "province_code", length = 10)
    private String provinceCode;

    @Column(name = "province_name", length = 100)
    private String provinceName;

    @Column(name = "calculate_start_persian_date", length = 10)
    private String calculateStartPersianDate;

    @Column(name = "calculate_end_persian_date", length = 10)
    private String calculateEndPersianDate;

    @Column(name = "pension_confirm_user", length = 10)
    private String pensionConfirmUser;

    @Column(name = "pension_confirm_persian_date")
    private String pensionConfirmPersianDate;

    @Column(name = "financial_confirm_user", length = 10)
    private String financialConfirmUser;

    @Column(name = "financial_confirm_persian_date")
    private String financialConfirmPersianDate;

    @Column(name = "branch_manager_confirm_user", length = 10)
    private String branchManagerConfirmUser;

    @Column(name = "branch_manager_confirm_persian_date")
    private String branchManagerConfirmPersianDate;

}
