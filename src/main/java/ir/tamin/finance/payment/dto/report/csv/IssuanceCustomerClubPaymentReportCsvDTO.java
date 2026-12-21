package ir.tamin.finance.payment.dto.report.csv;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class IssuanceCustomerClubPaymentReportCsvDTO {

    @JsonProperty("شناسه پرداخت متمرکز")
    private Long paymentId;

    @JsonProperty("نام")
    private String firstName;

    @JsonProperty("نام خانوادگی")
    private String lastName;

    @JsonProperty("کد ملی")
    private String nationalCode;

    @JsonProperty("ملیت")
    private String nationality;

    @JsonProperty("مبلغ")
    private Long amount;

    @JsonProperty("کد نوع پرداخت")
    private String subSystemCode;

    @JsonProperty("نوع پرداخت")
    private String subSystemTitle;

    @JsonProperty("نوع متقاضی")
    private String applicationType;

    @JsonProperty("وضعیت پرداخت")
    private String lastStatus;

    @JsonProperty("شماره وام")
    private String loanNumber;

    @JsonProperty("شماره قسط")
    private String installmentNumber;

}
